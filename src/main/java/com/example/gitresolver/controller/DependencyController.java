package com.example.gitresolver.controller;

import com.example.gitresolver.model.DependencyDiffResponse;
import com.example.gitresolver.model.DependencyRequest;
import com.example.gitresolver.model.DependencyNode;
import com.example.gitresolver.service.DependencyDiffService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dependencies")
public class DependencyController {
    private final DependencyDiffService diffService;

    public DependencyController(DependencyDiffService diffService) {
        this.diffService = diffService;
    }

    @PostMapping("/diff")
    public ResponseEntity<DependencyDiffResponse> diff(@RequestBody DependencyRequest request) throws Exception {
        List<DependencyNode> nodes = diffService.diff(request.getRepo(), request.getVersionA(), request.getVersionB());
        return ResponseEntity.ok(new DependencyDiffResponse(nodes));
    }
}
