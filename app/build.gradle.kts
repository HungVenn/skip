plugins { id("com.android.application") }
android {
 namespace = "com.autoskip.app"
 compileSdk = 36
 defaultConfig { applicationId = "com.autoskip.app"; minSdk = 26; targetSdk = 36; versionCode = 2; versionName = "2.0" }
}
dependencies { implementation("com.google.android.material:material:1.14.0-alpha01") }
