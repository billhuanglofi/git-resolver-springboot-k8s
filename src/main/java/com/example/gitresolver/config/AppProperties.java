package com.example.gitresolver.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "resolver")
public class AppProperties {
    /** Base URL prefix for Git repositories (e.g., https://alm-github.system.uk.xxx/pol/). */
    private String gitBaseUrl;

    /** Optional personal access token for Git auth. */
    private String gitToken;

    /** GroupId prefix to include from dependency trees (e.g., com.xxx.xxx). */
    private String includeGroupPrefix;

    /** Nexus URL for documentation/links. */
    private String nexusUrl;

    /** Working directory for cloning and build execution. Defaults to system temp if not set. */
    private String workdir;

    public String getGitBaseUrl() {
        return gitBaseUrl;
    }

    public void setGitBaseUrl(String gitBaseUrl) {
        this.gitBaseUrl = gitBaseUrl;
    }

    public String getGitToken() {
        return gitToken;
    }

    public void setGitToken(String gitToken) {
        this.gitToken = gitToken;
    }

    public String getIncludeGroupPrefix() {
        return includeGroupPrefix;
    }

    public void setIncludeGroupPrefix(String includeGroupPrefix) {
        this.includeGroupPrefix = includeGroupPrefix;
    }

    public String getNexusUrl() {
        return nexusUrl;
    }

    public void setNexusUrl(String nexusUrl) {
        this.nexusUrl = nexusUrl;
    }

    public String getWorkdir() {
        return workdir;
    }

    public void setWorkdir(String workdir) {
        this.workdir = workdir;
    }
}
