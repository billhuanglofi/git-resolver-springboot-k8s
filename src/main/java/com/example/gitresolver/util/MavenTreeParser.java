package com.example.gitresolver.util;

import com.example.gitresolver.model.DependencyNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MavenTreeParser {
    private static final Pattern LINE_PATTERN = Pattern.compile(".*?([| ]*)(?:\\+-|\\\\-)(.+)");
    private static final Pattern COORD_PATTERN = Pattern.compile("(?<group>[^:]+):(?<artifact>[^:]+):[^:]*:(?<version>[^:]+)(?::(?<scope>[^:]+))?");

    private MavenTreeParser() {
    }

    /**
     * Parse Maven dependency:tree text output into a hierarchy of DependencyNode children from the artificial root.
     */
    public static List<DependencyNode> parse(List<String> lines, String includePrefix, boolean assignToA) {
        List<DependencyNode> roots = new ArrayList<>();
        Deque<DependencyNode> stack = new ArrayDeque<>();
        Deque<Integer> levelStack = new ArrayDeque<>();

        for (String raw : lines) {
            if (!raw.contains("+-") && !raw.contains("\\-")) {
                continue;
            }
            Matcher lineMatcher = LINE_PATTERN.matcher(raw);
            if (!lineMatcher.matches()) {
                continue;
            }
            String indent = lineMatcher.group(1);
            String coords = lineMatcher.group(2).trim();
            Matcher coordMatcher = COORD_PATTERN.matcher(coords);
            if (!coordMatcher.find()) {
                continue;
            }
            String group = coordMatcher.group("group");
            if (includePrefix != null && !includePrefix.isBlank() && !group.startsWith(includePrefix)) {
                continue;
            }
            String artifact = coordMatcher.group("artifact");
            String version = coordMatcher.group("version");
            String scope = coordMatcher.group("scope");

            int level = indent.length() / 3; // each level typically adds "|  " or "   "
            DependencyNode node = new DependencyNode(group, artifact);
            if (assignToA) {
                node.setVersionA(version);
            } else {
                node.setVersionB(version);
            }
            node.setScope(scope);

            while (!levelStack.isEmpty() && levelStack.peek() >= level) {
                levelStack.pop();
                stack.pop();
            }
            if (stack.isEmpty()) {
                roots.add(node);
            } else {
                stack.peek().addChild(node);
            }
            stack.push(node);
            levelStack.push(level);
        }
        return roots;
    }
}
