package com.example.gitresolver.model;

public class DependencyRequest {
    private String repo; // repository name without base prefix
    private String versionA;
    private String versionB;

    public String getRepo() {
        return repo;
    }

    public void setRepo(String repo) {
        this.repo = repo;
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
}
