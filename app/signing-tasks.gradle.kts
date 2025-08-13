import java.io.File
import java.util.Properties

fun getAndroidSdkPath(projectDir: File): File {
    val localProperties = File(projectDir, "../local.properties")
    if (!localProperties.exists()) {
        throw GradleException("local.properties file not found. Please set ANDROID_HOME or ANDROID_SDK_ROOT.")
    }

    val props = Properties().apply {
        load(localProperties.inputStream())
    }

    val sdkPath = props.getProperty("sdk.dir")
        ?: throw GradleException("sdk.dir not found in local.properties.")

    return File(sdkPath)
}

fun findApkSignerPath(projectDir: File): String {
    val sdkRoot = getAndroidSdkPath(projectDir)
    val buildToolsDir = File(sdkRoot, "build-tools")
    if (!buildToolsDir.exists()) throw GradleException("Build tools directory not found: $buildToolsDir")

    val buildTools = buildToolsDir.listFiles()
        ?.filter { it.isDirectory }
        ?.sortedByDescending { it.name }
        ?.firstOrNull { File(it, "apksigner").exists() || File(it, "apksigner.bat").exists() }
        ?: throw GradleException("No apksigner tool found in build-tools directory")

    val signer = File(buildTools, "apksigner")
    val signerBat = File(buildTools, "apksigner.bat")
    return if (signer.exists()) signer.absolutePath else signerBat.absolutePath
}

val checkApkSignature by tasks.registering {
    group = "verification"
    description = "Verifies APK signature"

    doLast {
        val apksignerPath = findApkSignerPath(project.projectDir)
        exec {
            commandLine(
                apksignerPath,
                "verify",
                "--verbose",
                "--print-certs",
                "${layout.buildDirectory.get().asFile}/outputs/apk/release/app-release.apk"
            )
        }
    }
}