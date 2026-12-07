@file:Suppress("UnstableApiUsage")

plugins {
    id("net.fabricmc.fabric-loom-remap")
    id("dev.kikugie.postprocess.jsonlang")
    id("me.modmuss50.mod-publish-plugin")
    id("maven-publish")
}

val minecraft = stonecutter.current.version
val mcVersion = stonecutter.current.project.substringBeforeLast('-')

tasks.named<ProcessResources>("processResources") {
    duplicatesStrategy = DuplicatesStrategy.WARN

    fun prop(name: String) = project.property(name) as String

    val props = HashMap<String, String>().apply {
        this["version"] = prop("mod.version") + "+" + prop("deps.minecraft")
        this["minecraft"] = prop("mod.mc_dep_fabric")
    }

    filesMatching(listOf("fabric.mod.json", "META-INF/neoforge.mods.toml", "META-INF/mods.toml")) {
        expand(props)
    }

}

tasks.named("processResources") {
    dependsOn(":${stonecutter.current.project}:stonecutterGenerate")
}

version = "${property("mod.version")}+${property("deps.minecraft")}-fabric"
base.archivesName = property("mod.id") as String

loom {
    accessWidenerPath = rootProject.file("src/main/resources/${property("mod.id")}.accesswidener")
}

jsonlang {
    languageDirectories = listOf("assets/${property("mod.id")}/lang")
    prettyPrint = true
}

repositories {
    mavenLocal()
    maven {
        name = "shedaniel (Cloth Config)"
        url = uri("https://maven.shedaniel.me/")
        content {
            includeGroupAndSubgroups("me.shedaniel")
        }
    }
    maven {
        name = "Terraformers (Mod Menu)"
        url = uri("https://maven.terraformersmc.com/releases/")
        content {
            includeGroupAndSubgroups("com.terraformersmc")
            includeGroupAndSubgroups("dev.emi")
        }
    }
    maven {
        name = "Modrinth"
        url = uri("https://api.modrinth.com/maven")
        content {
            includeGroupAndSubgroups("maven.modrinth")
        }
    }
    maven {
        name = "Sisby Maven"
        url = uri("https://repo.sleeping.town/")
        content {
            includeGroupAndSubgroups("folk.sisby")
        }
    }
    maven {
        name = "Xander Maven"
        url = uri("https://maven.isxander.dev/releases")
        content {
            includeGroupAndSubgroups("dev.isxander")
            includeGroupAndSubgroups("org.quiltmc.parsers")
        }
    }
    maven {
        name = "Nucleoid Maven (Polymer)"
        url = uri("https://maven.nucleoid.xyz")
        content {
            includeGroupAndSubgroups("eu.pb4")
            includeGroupAndSubgroups("xyz.nucleoid")
        }
    }
    maven {
        name = "Fuzs Mod Resources"
        url = uri("https://raw.githubusercontent.com/Fuzss/modresources/main/maven/")
        content {
            includeGroupAndSubgroups("fuzs")
        }
    }
    maven {
        name = "cassian's maven"
        url = uri("https://maven.cassian.cc")
        content {
            includeGroupAndSubgroups("cc.cassian")
        }
    }
    flatDir { dirs(file("$rootDir/libs")) }
    maven {
        name = "Parchment Mappings"
        url = uri("https://maven.parchmentmc.org")
        content {
            includeGroupAndSubgroups("org.parchmentmc")
        }
    }
    maven( "https://jitpack.io/") {
        content {
            includeGroup("com.github.Chocohead")
            name = "Jitpack (Fabric ASM)"
        }
    }
}


fabricApi {
    configureDataGeneration() {
        client = true
        modId = "pyrite"
        outputDirectory = file("$rootDir/src/main/datagen/$minecraft")
    }
}

//sourceSets.main {
//    resources.srcDir(rootProject.file("src/main/versioned/${minecraft}"))
//}

dependencies {
    minecraft("com.mojang:minecraft:${property("deps.minecraft")}")
    mappings(loom.layered {
        officialMojangMappings()
        parchment("org.parchmentmc.data:parchment-${property("deps.parchment")}@zip")
    })
    modImplementation("net.fabricmc:fabric-loader:${property("deps.fabric-loader")}")

    modImplementation("net.fabricmc.fabric-api:fabric-api:${property("deps.fabric-api")}")
    modImplementation("cc.cassian.asphodel:asphodel-api-fabric:${property("deps.asphodel")}+${property("deps.minecraft")}")

    modCompileOnly("maven.modrinth:columns:${property("deps.columns")}")

    // YACL
    if (hasProperty("deps.yacl")) {
        modCompileOnly("dev.isxander:yet-another-config-lib:${property("deps.yacl")}-fabric")
        modLocalRuntime("dev.isxander:yet-another-config-lib:${property("deps.yacl")}-fabric")
    } else {
        modCompileOnly("dev.isxander:yet-another-config-lib:3.7.1+1.21.6-neoforge") {
            isTransitive = false
        }
    }
    // Mod Menu
    if (hasProperty("deps.modmenu")) {
        modCompileOnly("maven.modrinth:modmenu:${property("deps.modmenu")}")
        modRuntimeOnly("maven.modrinth:modmenu:${property("deps.modmenu")}")
    } else {
        modCompileOnly("com.terraformersmc:modmenu:18.0.0-alpha.8")
    }

    modCompileOnly("vectorwing:FarmersDelight:${property("deps.fd")}+refabricated") {
        exclude(group = "net.fabricmc")
        exclude(group = "me.shedaniel")
    }
    modLocalRuntime("vectorwing:FarmersDelight:${property("deps.fd")}+refabricated") {
        exclude(group = "net.fabricmc")
        exclude(group = "me.shedaniel")
    }
    modCompileOnly("dev.emi:emi-fabric:${property("deps.emi")}+${property("deps.minecraft")}:api")
    modLocalRuntime("dev.emi:emi-fabric:${property("deps.emi")}+${property("deps.minecraft")}")

    modCompileOnly("maven.modrinth:more-chest-variants-lieonlion:${property("deps.lolmcv")}-Fabric") {
        exclude(group = "net.fabricmc")
        exclude(group = "me.shedaniel")
    }
    modCompileOnly("maven.modrinth:quad:${property("deps.quad")}-Fabric")
    modImplementation("maven.modrinth:vanillabackport:pdLJZwZ1")
    modImplementation("maven.modrinth:i6fiqm5y:UBpoaJQa")
    modCompileOnly("maven.modrinth:totally-lit:${property("deps.totally_lit")}")
    implementation("org.jspecify:jspecify:1.0.0")


}

configurations.all {
    resolutionStrategy {
        force("net.fabricmc:fabric-loader:${property("deps.fabric-loader")}")
    }
}

stonecutter {
    replacements.string {
        direction = eval(current.version, ">1.21.2")
        replace("ResourceLocation", "Identifier")
    }
    replacements.string {
        direction = eval(current.version, ">26.3")
        replace("net.minecraft.client.renderer.RenderPipelines", "net.minecraft.client.gui.GuiPipeline")
        replace("RenderPipelines.GUI_TEXTURED", "GuiPipeline.TEXTURED")
    }
}

tasks {
    processResources {
        exclude("**/neoforge.mods.toml", "**/mods.toml", ".cache/**")
    }

    register<Copy>("buildAndCollect") {
        group = "build"
        from(jar.map { it.archiveFile })
        into(rootProject.layout.buildDirectory.file("libs/${project.property("mod.version")}"))
        dependsOn("build")
    }
}

loom.runs.named("server") {
    isIdeConfigGenerated = false
}

java {
    withSourcesJar()
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

val additionalVersionsStr = findProperty("publish.additionalVersions") as String?
val additionalVersions: List<String> = additionalVersionsStr
    ?.split(",")
    ?.map { it.trim() }
    ?.filter { it.isNotEmpty() }
    ?: emptyList()

publishMods {
    file = tasks.jar.map { it.archiveFile.get() }

    // one of BETA, ALPHA, STABLE
    type = STABLE
    displayName = "${property("mod.name")} ${property("mod.version")} for ${stonecutter.current.version} Fabric"
    version = "${property("mod.version")}+${property("deps.minecraft")}-fabric"
    changelog = provider { rootProject.file("CHANGELOG-LATEST.md").readText() }
    modLoaders.add("fabric")

    modrinth {
        additionalFiles.from(tasks.named<org.gradle.jvm.tasks.Jar>("sourcesJar").map { it.archiveFile.get() })
        projectId = property("publish.modrinth") as String
        accessToken = env.MODRINTH_API_KEY.orNull()
        minecraftVersions.add(property("deps.minecraft").toString())
        minecraftVersions.addAll(additionalVersions)
        requires("fabric-api")
        requires("asphodel-api")
        if (hasProperty("deps.emi")) {
            optional("emi")
        }
        if (hasProperty("deps.rrv")) {
            optional("rrv")
        }
    }

    curseforge {
        projectId = property("publish.curseforge") as String
        accessToken = env.CURSEFORGE_API_KEY.orNull()
        minecraftVersions.add(property("deps.minecraft").toString())
        minecraftVersions.addAll(additionalVersions)
        requires("fabric-api")
        requires("asphodel-api")
        if (hasProperty("deps.rrv")) {
            optional("rrv")
        }
        client = true
        server = true
    }
}
