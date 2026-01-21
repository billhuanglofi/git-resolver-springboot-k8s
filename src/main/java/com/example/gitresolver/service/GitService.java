package com.example.gitresolver.service;

import com.example.gitresolver.config.AppProperties;
import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.eclipse.jgit.transport.UsernamePasswordCredentialsProvider;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Service
public class GitService {
    private final AppProperties properties;

    public GitService(AppProperties properties) {
        this.properties = properties;
    }

    public Path cloneAndCheckout(String repoName, String version) throws IOException, GitAPIException {
        Path workdir = resolveWorkdir();
        Path repoDir = workdir.resolve(repoName + "-" + version + "-" + UUID.randomUUID());
        Files.createDirectories(repoDir);

        String remote = properties.getGitBaseUrl();
        if (remote != null && !remote.endsWith("/")) {
            remote = remote + "/";
        }
        remote = remote + repoName;

        Git.cloneRepository()
                .setURI(remote)
                .setDirectory(repoDir.toFile())
                .setCredentialsProvider(credentialsProvider())
                .call()
                .checkout()
                .setName(version)
                .call();

        return repoDir;
    }

    private UsernamePasswordCredentialsProvider credentialsProvider() {
        if (properties.getGitToken() == null || properties.getGitToken().isBlank()) {
            return null;
        }
        return new UsernamePasswordCredentialsProvider(properties.getGitToken(), "");
    }

    private Path resolveWorkdir() throws IOException {
        if (properties.getWorkdir() != null && !properties.getWorkdir().isBlank()) {
            return Path.of(properties.getWorkdir());
        }
        return Files.createTempDirectory("git-resolver-");
    }
}
