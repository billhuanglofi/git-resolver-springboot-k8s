package com.example.gitresolver.service;

import com.example.gitresolver.config.AppProperties;
import org.apache.maven.shared.invoker.DefaultInvocationRequest;
import org.apache.maven.shared.invoker.DefaultInvoker;
import org.apache.maven.shared.invoker.InvocationRequest;
import org.apache.maven.shared.invoker.InvocationResult;
import org.apache.maven.shared.invoker.Invoker;
import org.apache.maven.shared.invoker.PrintStreamHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

@Service
public class MavenDependencyService {
    private static final Logger log = LoggerFactory.getLogger(MavenDependencyService.class);
    private final AppProperties properties;

    public MavenDependencyService(AppProperties properties) {
        this.properties = properties;
    }

    /** Runs mvn dependency:tree and returns raw lines. */
    public List<String> dependencyTree(File baseDir) throws Exception {
        InvocationRequest request = new DefaultInvocationRequest();
        request.setPomFile(new File(baseDir, "pom.xml"));
        request.setGoals(Arrays.asList("dependency:tree"));
        request.setBatchMode(true);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStreamHandler handler = new PrintStreamHandler(new PrintStream(output, true, StandardCharsets.UTF_8), true);
        request.setOutputHandler(handler);
        request.setErrorHandler(handler);

        Invoker invoker = new DefaultInvoker();
        InvocationResult result = invoker.execute(request);
        String content = output.toString(StandardCharsets.UTF_8);
        log.debug("Maven output: {}", content);
        if (result.getExitCode() != 0) {
            throw new IllegalStateException("mvn dependency:tree failed: " + result.getExitCode() + "\n" + content);
        }
        return content.lines().toList();
    }
}
