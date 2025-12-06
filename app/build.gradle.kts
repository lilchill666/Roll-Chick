import com.github.megatronking.stringfog.plugin.StringFogExtension
import io.github.valacuz.proguard.dictionary.DictionaryGeneratorPluginExtension
import io.github.valacuz.proguard.dictionary.tasks.generate.strategy.ObfuscationStrategy
import org.gradle.kotlin.dsl.configure
import kotlin.random.Random

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("io.github.valacuz.proguard-dictionary-generator")
    id("stringfog")
    alias(libs.plugins.compose.compiler)
}

extensions.configure(DictionaryGeneratorPluginExtension::class) {
    createConfigFile = true
    configFilePath = DictionaryGeneratorPluginExtension.DEFAULT_CONFIG_FILE_PATH
    fieldMethodObfuscationStrategy = ObfuscationStrategy.RANDOM_CHARACTERS
    classObfuscationStrategy = ObfuscationStrategy.RANDOM_CHARACTERS
    packageObfuscationStrategy = ObfuscationStrategy.RANDOM_CHARACTERS
    variantNameFilter = null // Regex pattern
}

configure<StringFogExtension> {
    enable = true
    implementation = "com.github.megatronking.stringfog.xor.StringFogImpl"
    fogPackages = arrayOf(rootProject.extra["bundle"] as String)
    kg = com.github.megatronking.stringfog.plugin.kg.RandomKeyGenerator()
    mode = com.github.megatronking.stringfog.plugin.StringFogMode.base64
}
android {
    applicationVariants.all {
        val appName = rootProject.extra["app_name"] as String
        resValue("string", "app_name", appName)
    }

    namespace = rootProject.extra["bundle"] as String

    compileSdk = rootProject.extra["compileSdk"] as Int

    defaultConfig {
        applicationId = rootProject.extra["bundle"] as String
        minSdk = rootProject.extra["minSdk"] as Int
        targetSdk = rootProject.extra["targetSdk"] as Int
        versionCode = rootProject.extra["versionCode"] as Int
        versionName = rootProject.extra["versionName"] as String
    }

    buildTypes {
        release {
            isMinifyEnabled = rootProject.extra["isMinifyEnabled"] as Boolean
            isShrinkResources = rootProject.extra["isShrinkResources"] as Boolean
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro", "valacuz.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.valueOf(rootProject.extra["javaVersion"] as String)
        targetCompatibility = JavaVersion.valueOf(rootProject.extra["javaVersion"] as String)
    }
    kotlinOptions {
        jvmTarget = rootProject.extra["jvmTarget"] as String
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(libs.coil.compose)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.material)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.stringfog.xor)
    implementation("com.google.android.gms:play-services-ads-identifier:18.2.0")
    implementation("com.appsflyer:af-android-sdk:6.17.5")
    implementation("com.onesignal:OneSignal:[4.0.0, 4.99.99]")
    implementation("com.android.installreferrer:installreferrer:2.2")
}

tasks.register("rebundle") {
    val newBundle = rootProject.extra["bundle"] as String
    val oldBundle = getCurrentBundleViaRecursion(file("${projectDir}/src/main/java"))
        .replace("java.", "")

    onlyIf { newBundle != oldBundle }

    doLast {
        changeBundleInManifest(oldBundle, newBundle)
        val newFolder = file("${projectDir}/src/main/java/${newBundle.replace(".", "/")}")
        val currentFolder = file("${projectDir}/src/main/java/${oldBundle.replace(".", "/")}")
        currentFolder.copyRecursively(newFolder)
        currentFolder.apply {
            deleteRecursively()
            deleteOldFiles(this)
        }
        getAllProjectFilesViaRecursion(newFolder).forEach { file ->
            file.inputStream().use { fis ->
                val reBundled = fis.readBytes().decodeToString()
                    .replace(oldBundle, newBundle)
                file.outputStream().use { fos ->
                    fos.write(reBundled.encodeToByteArray())
                }
            }
        }
    }
}

fun changeBundleInManifest(oldBundle: String, newBundle: String) {
    file("${projectDir}/src/main/AndroidManifest.xml").apply {
        this.inputStream().use { fis ->
            val reBundled = fis.readBytes().decodeToString()
                .replace(oldBundle, newBundle)
            this.outputStream().use { fos ->
                fos.write(reBundled.encodeToByteArray())
            }
        }
    }
}

fun getCurrentBundleViaRecursion(file: File): String {
    return if ((file.listFiles()?.count() ?: 0) > 1) file.name
    else file.name + "." + getCurrentBundleViaRecursion(file.listFiles()!![0])
}

fun deleteOldFiles(file: File) {
    if ((file.listFiles()?.count() ?: 0) == 0) {
        file.delete()
        deleteOldFiles(file.parentFile)
    }
}

fun getAllProjectFilesViaRecursion(file: File): List<File> {
    return if (file.listFiles() == null) listOf(file)
    else file.listFiles()!!.map {
        getAllProjectFilesViaRecursion(it)
    }.flatten()
}