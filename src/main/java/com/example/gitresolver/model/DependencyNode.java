package com.example.gitresolver.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DependencyNode {
    private String groupId;
    private String artifactId;
    private String versionA;
    private String versionB;
    private String scope;
    private List<DependencyNode> dependencies = new ArrayList<>();

    public DependencyNode() {
    }

    public DependencyNode(String groupId, String artifactId) {
        this.groupId = groupId;
        this.artifactId = artifactId;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getArtifactId() {
        return artifactId;
    }

    public void setArtifactId(String artifactId) {
        this.artifactId = artifactId;
    }

    public String getVersionA() {
        return versionA;
    }

    public void setVersionA(String versionA) {
        this.versionA = versionA;
    }

    public String getVersionB() {
        return versionB;
    }

    public void setVersionB(String versionB) {
        this.versionB = versionB;
    }

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public List<DependencyNode> getDependencies() {
        return dependencies;
    }

    public void setDependencies(List<DependencyNode> dependencies) {
        this.dependencies = dependencies;
    }

    public void addChild(DependencyNode child) {
        this.dependencies.add(child);
    }

    public String coordinateKey() {
        return groupId + ":" + artifactId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DependencyNode that)) return false;
        return Objects.equals(groupId, that.groupId) && Objects.equals(artifactId, that.artifactId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(groupId, artifactId);
    }
}
