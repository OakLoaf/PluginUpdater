plugins {
    id("updater.modrinth-base")
}

modrinth {
    if (System.getenv("RELEASE_TYPE") == "release") {
        versionNumber.set(rootProject.version.toString())
        changelog.set(rootProject.getChangelogSinceLastTag())
    } else {
        versionNumber.set("${rootProject.version}+${rootProject.getCurrentCommitHash()}")
    }
    uploadFile.set(file("build/libs/${rootProject.name}-${stripTrailing(project.name)}-${project.version}.jar"))
    versionType.set(System.getenv("RELEASE_TYPE"))
    gameVersions.addAll(
        "1.21.4", "1.21.5", "1.21.6", "1.21.7", "1.21.8", "1.21.9", "1.21.10", "1.21.11",
        "26.1", "26.1.1", "26.1.2",
        "26.2",
        "26.3",
        "26.4"
    )
}

tasks.modrinth {
    dependsOn("shadowJar")
}

private fun stripTrailing(str: String): String {
    return str
        .replace("-extension", "")
        .replace("-plugin", "")
}