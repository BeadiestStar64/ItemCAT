plugins {
    id("java-library")
    id("xyz.jpenilla.run-paper") version "3.1.0"
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.21.11-R0.1-SNAPSHOT")
    // 脆弱性対応
    compileOnly("com.google.guava:guava:33.8.0-jre")
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(21)
}

// ローカル環境の設定を取得
val ramDiskRoot = providers.gradleProperty("itemcat.ramDiskRoot")
    .orNull ?.let { file(it) }

// RAM Diskが指定されている場合のみ変更
ramDiskRoot?.let {
    layout.buildDirectory.set(it.resolve("build"))
}

tasks {
    runServer {
        // Configure the Minecraft version for our task.
        // This is the only required configuration besides applying the plugin.
        // Your plugin's jar (or shadowJar if present) will be used automatically.
        minecraftVersion("1.21.11")

        // RAM Diskが指定されている場合のみ変更
        ramDiskRoot?.let {
            runDirectory(it.resolve("server"))
        }

        downloadPlugins {
            url("https://download.luckperms.net/1680/bukkit/loader/LuckPerms-Bukkit-5.5.93.jar")
            modrinth("plugmanx", "j22EUw2Y")
        }

        jvmArgs("-Xms2G", "-Xmx2G", "-Dcom.mojang.eula.agree=true")
    }

    processResources {
        val props = mapOf("version" to version)
        filesMatching("paper-plugin.yml") {
            expand(props)
        }
    }
}
