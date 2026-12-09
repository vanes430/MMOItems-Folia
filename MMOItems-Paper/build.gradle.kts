plugins {
    id("org.gradle.java-library")
}

dependencies {
    compileOnly(project(":MMOItems-API"))
    compileOnly(libs.canvas.api)
    compileOnly(libs.mythiclib.dist)
}
