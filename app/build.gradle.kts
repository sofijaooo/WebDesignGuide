plugins {
 id("com.android.application")
 id("org.jetbrains.kotlin.android")
 id("org.jetbrains.kotlin.plugin.compose")
}
android {
 namespace = "com.example.webdesignguide"
 compileSdk = 35
 defaultConfig { applicationId = "com.example.webdesignguide"; minSdk = 24; targetSdk = 34; versionCode = 1; versionName = "1.0" }
 buildFeatures { compose = true }
 compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
 kotlinOptions { jvmTarget = "17" }
}
dependencies {
 implementation("androidx.core:core-ktx:1.15.0")
 implementation("androidx.appcompat:appcompat:1.7.0")
 implementation("com.google.android.material:material:1.12.0")
 implementation("androidx.recyclerview:recyclerview:1.3.2")
 implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")
 implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7")
 implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.7")
 implementation("androidx.navigation:navigation-fragment-ktx:2.8.5")
 implementation("androidx.navigation:navigation-ui-ktx:2.8.5")
 implementation(platform("androidx.compose:compose-bom:2024.10.01"))
 implementation("androidx.compose.ui:ui")
 implementation("androidx.compose.material3:material3")
 testImplementation("junit:junit:4.13.2")
}
