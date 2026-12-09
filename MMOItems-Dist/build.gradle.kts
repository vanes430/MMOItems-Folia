import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

description = "A great item solution for your RPG server!!"

plugins {
    id("org.gradle.java-library")
    id("com.gradleup.shadow") version "9.6.1"
}

// Packaging-only project, as the old Maven dist module was: merges the
// API, Paper and Bukkit listener modules into the deployable fat jar.
dependencies {
    implementation(project(":MMOItems-API"))
    implementation(project(":MMOItems-Paper"))
    compileOnly(libs.canvas.api)
    compileOnly(libs.mythiclib.dist)
    compileOnly("fr.phoenixdevt:Profile-API:1.1") {
        isTransitive = false
        exclude(group = "net.md-5")
    }
}

tasks.named<ShadowJar>("shadowJar") {
    archiveFileName.set("MMOItems-${project.version}.jar")
    archiveClassifier.set("")
    destinationDirectory.set(layout.projectDirectory.dir("../target"))
    dependencies {
        exclude { it.moduleGroup == "org.spigotmc" || it.moduleGroup == "io.canvasmc.canvas" }
    }
}

tasks.named("build") {
    dependsOn("shadowJar")
}

tasks.named<Jar>("jar") {
    enabled = false
}

tasks.withType<ProcessResources>().configureEach {
    val pv = version.toString()
    inputs.property("projectVersion", pv)
    filesMatching("plugin.yml") {
        expand("version" to pv, "description" to project.description.toString())
    }
}
