plugins {
    id("net.fabricmc.fabric-loom")
}

version = "${project.property("mod_version")}+${project.property("minecraft_version")}"
group = project.property("mod_group").toString()

base {
    archivesName.set(project.property("mod_id").toString())
}

repositories {
    fun strictMaven(url: String, alias: String, vararg groups: String) = exclusiveContent {
        forRepository { maven(url) { name = alias } }
        filter { groups.forEach(::includeGroup) }
    }
    strictMaven("https://maven.shedaniel.me/", "Shedaniel", "me.shedaniel.cloth")
    strictMaven("https://maven.terraformersmc.com/releases/", "Terraformers", "com.terraformersmc")
}

dependencies {
    minecraft("com.mojang:minecraft:${project.property("minecraft_version")}")
    implementation("net.fabricmc:fabric-loader:${project.property("loader_version")}")
    implementation("net.fabricmc.fabric-api:fabric-api:${project.property("fabric_api_version")}")
    implementation("com.terraformersmc:modmenu:${project.property("modmenu_version")}")
    implementation("me.shedaniel.cloth:cloth-config-fabric:${project.property("cloth_config_version")}") {
        exclude(group = "net.fabricmc.fabric-api")
    }
}

loom {
    decompilerOptions.named("vineflower") {
        options.put("mark-corresponding-synthetics", "1")
    }

    runConfigs.all {
        generateRunConfig = true
        runDirectory = project.file("run")
        jvmArguments.add("-Dmixin.debug.export=true")
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(25)
}

java {
    withSourcesJar()
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

tasks.processResources {
    val props = mapOf(
        "id" to project.property("mod_id").toString(),
        "name" to project.property("mod_name").toString(),
        "version" to project.version.toString(),
        "minecraft" to "~${project.property("minecraft_version")}",
        "java" to "JAVA_25"
    )
    inputs.properties(props)

    filesMatching("fabric.mod.json") {
        expand(props)
    }

    filesMatching("*.mixins.json") {
        expand("java" to "JAVA_25")
    }
}
