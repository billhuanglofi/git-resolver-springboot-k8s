package com.example.gitresolver.model;

import java.util.ArrayList;
import java.util.List;

public class DependencyDiffResponse {
    private List<DependencyNode> dependencies = new ArrayList<>();

    public DependencyDiffResponse() {
    }

    public DependencyDiffResponse(List<DependencyNode> dependencies) {
        this.dependencies = dependencies;
    }

    public List<DependencyNode> getDependencies() {
        return dependencies;
    }

    public void setDependencies(List<DependencyNode> dependencies) {
        this.dependencies = dependencies;
    }
}
