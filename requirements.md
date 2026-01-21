### I want to create a springboot application which can receive repo/versionA;/versionB then return result as json back to frontend.
```json
{
    "dependencies":[
        {"groupId": "com.company.xx",
        "artifactId":"pol-lib-a",
        "versionA":"1.0.0",
        "versionB":"1.2.0",
        "dependencies":[]},
        {"groupId": "com.company.xx",
        "artifactId":"pol-lib-b",
        "versionA":"1.0.1",
        "versionB":"1.2.1",
        "dependencies":[
            {"groupId": "com.company.xx",
            "artifactId":"pol-lib-a",
            "versionA":"1.0.0",
            "versionB":"1.2.0",
            "dependencies":[]}]
        }
    ]
}
```

#### implementation solution
1. Springboot running on distroless container.
2. the pod is running on k8s.
3. github prefix: https://alm-github.system.uk.xxx/pol/
4. internal nexus: https://nexus305.xxx.com
5. given repo, the application need to check dependency tree of both versionA and versionB, includes groupId: com.xxx.xxx
6. we can create k8s job which is none distroless to run the maven dependency tree.