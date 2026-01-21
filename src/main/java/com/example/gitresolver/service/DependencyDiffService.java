package com.example.gitresolver.service;

import com.example.gitresolver.config.AppProperties;
import com.example.gitresolver.model.DependencyNode;
import com.example.gitresolver.util.MavenTreeParser;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DependencyDiffService {
    private final GitService gitService;
    private final MavenDependencyService mavenDependencyService;
    private final AppProperties properties;

    public DependencyDiffService(GitService gitService,
                                 MavenDependencyService mavenDependencyService,
                                 AppProperties properties) {
        this.gitService = gitService;
        this.mavenDependencyService = mavenDependencyService;
        this.properties = properties;
    }

    public List<DependencyNode> diff(String repo, String versionA, String versionB) throws Exception {
        Path repoA = gitService.cloneAndCheckout(repo, versionA);
        Path repoB = gitService.cloneAndCheckout(repo, versionB);

        List<String> linesA = mavenDependencyService.dependencyTree(repoA.toFile());
        List<String> linesB = mavenDependencyService.dependencyTree(repoB.toFile());

        List<DependencyNode> treeA = MavenTreeParser.parse(linesA, properties.getIncludeGroupPrefix(), true);
        List<DependencyNode> treeB = MavenTreeParser.parse(linesB, properties.getIncludeGroupPrefix(), false);

        return merge(treeA, treeB);
    }

    private List<DependencyNode> merge(List<DependencyNode> a, List<DependencyNode> b) {
        Map<String, DependencyNode> merged = new HashMap<>();
        for (DependencyNode node : a) {
            merged.put(node.coordinateKey(), cloneShallow(node));
        }
        for (DependencyNode node : b) {
            merged.merge(node.coordinateKey(), cloneShallow(node), (existing, incoming) -> {
                existing.setVersionB(incoming.getVersionB());
                if (existing.getVersionA() == null) {
                    existing.setVersionA(incoming.getVersionA());
                }
                return existing;
            });
        }

        for (DependencyNode node : a) {
            merged.get(node.coordinateKey()).setDependencies(merge(node.getDependencies(), findChildren(b, node.coordinateKey())));
        }
        for (DependencyNode node : b) {
            DependencyNode target = merged.get(node.coordinateKey());
            if (target.getDependencies() == null || target.getDependencies().isEmpty()) {
                target.setDependencies(merge(new ArrayList<>(), node.getDependencies()));
            }
        }

        return new ArrayList<>(merged.values());
    }

    private List<DependencyNode> findChildren(List<DependencyNode> list, String key) {
        return list.stream()
                .filter(n -> key.equals(n.coordinateKey()))
                .findFirst()
                .map(DependencyNode::getDependencies)
                .orElseGet(ArrayList::new);
    }

    private DependencyNode cloneShallow(DependencyNode source) {
        DependencyNode node = new DependencyNode(source.getGroupId(), source.getArtifactId());
        node.setVersionA(source.getVersionA());
        node.setVersionB(source.getVersionB());
        node.setScope(source.getScope());
        node.setDependencies(new ArrayList<>());
        return node;
    }
}
