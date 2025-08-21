import org.gradle.api.tasks.Copy

plugins {
    kotlin("jvm") version "2.2.10"
    id("com.gradleup.shadow") version "8.3.0"
    id("xyz.jpenilla.run-paper") version "2.3.1"
}

group = "org.plugin"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/") {
        name = "papermc-repo"
    }
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.21.6-R0.1-SNAPSHOT")
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8")
    implementation("com.github.oshi:oshi-core:6.8.3")
}

tasks {
    runServer {
        // Configure the Minecraft version for our task.
        // This is the only required configuration besides applying the plugin.
        // Your plugin's jar (or shadowJar if present) will be used automatically.
        minecraftVersion("1.21")
    }
}

val targetJavaVersion = 21
kotlin {
    jvmToolchain(targetJavaVersion)
}

tasks.build {
    dependsOn("shadowJar")
}

tasks.processResources {
    val props = mapOf("version" to version)
    inputs.properties(props)
    filteringCharset = "UTF-8"
    filesMatching("plugin.yml") {
        expand(props)
    }
}
tasks.register<Copy>("copyPlugin"){
    dependsOn("build")
    from("C:\\Users\\HIMWL\\Documents\\code\\autoRestart\\build\\libs\\autoRestart-1.0-SNAPSHOT-all.jar")
    into("C:\\Users\\HIMWL\\Documents\\server\\plugins")
}

tasks.register<JavaExec>("startServer"){
    dependsOn("copyPlugin")
    workingDir("C:\\Users\\HIMWL\\Documents\\server")
    classpath("C:\\Users\\HIMWL\\Documents\\server\\leaf-1.21.6-29.jar")
}
