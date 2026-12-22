plugins {
    `java-library`
    `maven-publish`
}

repositories {
    mavenCentral()
}

publishing {
    publications {
        create<MavenPublication>("common") {
            from(components["java"])
            groupId = project.group.toString() + "." + project.name
        }
    }
}
