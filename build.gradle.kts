plugins {
    kotlin("jvm") version "2.4.21"
    id("org.jetbrains.dokka") version "2.3.0"
    id("com.vanniktech.maven.publish") version "0.37.0"
    id("ru.vyarus.github-info") version "2.0.0"
    id("org.hildan.github.changelog") version "3.0.0"
}

group = "org.hildan.ocr"
description = "A simple OCR that recognizes characters in an image given a set of base character images"

github {
    user = "joffrey-bion"
    license = "MIT"
}

changelog {
    githubUser = github.user
    futureVersionTag = project.version.toString()
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter-params:6.1.3")
}

tasks.test {
    useJUnitPlatform()
}

mavenPublishing {
    publishToMavenCentral()
    signAllPublications()

    pom {
        name.set(project.name)
        description.set(project.description)
        developers {
            developer {
                id.set("joffrey-bion")
                name.set("Joffrey Bion")
                email.set("joffrey.bion@gmail.com")
            }
        }
    }
}
