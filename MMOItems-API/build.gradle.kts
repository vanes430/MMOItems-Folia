plugins {
    id("org.gradle.java-library")
}

dependencies {
    // The one and only target platform + our MythicLib-Folia fork.
    compileOnly(libs.canvas.api)
    compileOnly(libs.mythiclib.dist)

    // Soft dependencies (compile-only, checked at runtime). Transitives are
    // not resolved: several of these plugins use dead/legacy repositories
    // whose POM parents no longer exist.
    compileOnly(libs.mmocore.api) { isTransitive = false }
    compileOnly(libs.mmoinventory.api) { isTransitive = false }
    compileOnly(libs.mythicenchants.dist) { isTransitive = false }
    compileOnly(libs.nexo) {
        isTransitive = false
        exclude(group = "net.byteflux")
    }
    compileOnly(libs.oraxen) {
        isTransitive = false
        exclude(group = "me.gabytm.util")
    }
    // Transitives allowed: AuraSkillsApi lives in the separate
    // auraskills-api artifact that api-bukkit depends on.
    compileOnly(libs.auraskills.api.bukkit) {
        exclude(group = "org.spongepowered")
    }
    compileOnly(libs.phatloots) { isTransitive = false }
    compileOnly(libs.placeholderapi) { isTransitive = false }
    // Selective MythicMobs API jar extracted from the premium 5.12.1 jar
    // (see tools/extract-mythicmobs-api.py) - compile-only, provided by the
    // MythicMobs plugin itself at runtime.
    compileOnly(files("../libs/mythicmobs-api-slim.jar"))
    compileOnly(libs.worldguard.bukkit) {
        isTransitive = false
        artifact { classifier = "dist" }
    }
    compileOnly(libs.worldedit.bukkit) {
        isTransitive = false
        artifact { classifier = "dist" }
    }
    compileOnly(libs.vault) { isTransitive = false }
    compileOnly(libs.fabled) { isTransitive = false }
    compileOnly(libs.ae.api) { isTransitive = false }
    compileOnly(libs.bossshop) { isTransitive = false }
    compileOnly(libs.heroes) { isTransitive = false }
    compileOnly(libs.mcmmo) { isTransitive = false }
    compileOnly(libs.mcrpg) { isTransitive = false }
    compileOnly(libs.rpl) { isTransitive = false }
    compileOnly(libs.skills) { isTransitive = false }
    compileOnly(libs.skillspro) { isTransitive = false }
    compileOnly(libs.battlelevels) { isTransitive = false }
    compileOnly(libs.trhologram) { isTransitive = false }
    compileOnly(libs.racesandclasses) { isTransitive = false }
    compileOnly(libs.aureliumskills) { isTransitive = false }
    compileOnly(libs.crazyenchantments) { isTransitive = false }
    // MMOCore-API references Citizens NPC types in its signatures.
    compileOnly(libs.citizensapi) { isTransitive = false }

    testImplementation(libs.canvas.api)
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}
