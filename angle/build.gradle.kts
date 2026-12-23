import java.util.Properties

plugins { id("com.android.application") }

android {
    namespace = "dev.tml.renderer.angle"
    compileSdk = 37
    defaultConfig {
        applicationId = "dev.tml.renderer.angle"
        minSdk = 28
        targetSdk = 37
        versionCode = 4
        versionName = "2.1.1-arm64"
    }
    val keyDir = File(System.getProperty("user.home"), ".android/tml-pocket-release")
    val credentials = keyDir.resolve("signing.properties")
    if (credentials.isFile) {
        val props = Properties().apply { credentials.inputStream().use { load(it) } }
        buildTypes.getByName("release").signingConfig = signingConfigs.create("localRelease") {
            storeFile = keyDir.resolve("release.p12")
            storeType = "PKCS12"
            storePassword = props.getProperty("storePassword")
            keyAlias = "tml-pocket"
            keyPassword = storePassword
        }
    }
}
