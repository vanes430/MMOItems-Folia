import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.jvm.toolchain.JavaLanguageVersion

// MMOItems for exactly one target: Canvas 26.1.2 (Folia/Paper API),
// built against our MythicLib-Folia fork (published to Maven local).
// Final output: one fat jar from :MMOItems-Dist into target/.

subprojects {
    version = "6.10.1-SNAPSHOT"
    group = "net.Indyuce"

    plugins.withId("java-library") {
        extensions.configure<JavaPluginExtension> {
            toolchain {
                languageVersion.set(JavaLanguageVersion.of(25))
            }
        }
        dependencies {
            add("compileOnly", libs.jetbrains.annotations)
        }
        tasks.withType<JavaCompile>().configureEach {
            options.encoding = "UTF-8"
            options.compilerArgs.add("-proc:none")
        }
        tasks.withType<Test>().configureEach {
            useJUnitPlatform()
        }
    }

    repositories {
        // Our MythicLib-Folia fork must win over the upstream snapshot.
        mavenLocal()
        mavenCentral()
        maven("https://maven.canvasmc.io/releases")
        maven("https://repo.papermc.io/repository/maven-public/")
        maven("https://libraries.minecraft.net/")
        maven("https://nexus.phoenixdevt.fr/repository/maven-public/")
        maven("https://mvn.lumine.io/repository/maven-public/")
        maven("https://repo.codemc.io/repository/maven-public/")
        maven("https://repo.codemc.org/repository/maven-public/")
        maven("https://repo.travja.dev/snapshots") {
            // Fabled's parent POM no longer exists; resolve the jar directly.
            metadataSources { artifact() }
        }
        maven("https://jitpack.io")
        maven("https://repo.extendedclip.com/content/repositories/placeholderapi/")
        maven("https://repo.extendedclip.com/releases/")
        maven("https://maven.enginehub.org/repo/")
        maven("https://maven.devs.beer/")
        maven("https://repo.nexomc.com/releases")
        maven("https://repo.oraxen.com/releases")
        maven("https://repo.inventivetalent.org/content/groups/public/")
        maven("https://s01.oss.sonatype.org/content/repositories/snapshots/")
        maven("https://clojars.org/repo/")
        maven("https://maven.citizensnpcs.co/repo")
    }

    // Legacy soft-dependencies drag in ancient org.bukkit:bukkit artifacts
    // that provide the same capability as the Canvas API. Always pick Canvas.
    configurations.configureEach {
        resolutionStrategy.capabilitiesResolution {
            withCapability("org.bukkit:bukkit") {
                select("io.canvasmc.canvas:canvas-api:26.1.2.build.+")
            }
        }
    }
}
