import java.util.Properties

plugins { id("com.android.application") }

android {
    namespace = "dev.tml.renderer.dxvk"
    compileSdk = 37
    defaultConfig {
        applicationId = "dev.tml.renderer.dxvk"
        minSdk = 28
        targetSdk = 37
        versionCode = 5
        versionName = "3.2.1-16k"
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
