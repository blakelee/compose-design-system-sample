plugins {
  alias(libs.plugins.androidApplication)
  alias(libs.plugins.composeCompiler)
}

android {
  namespace = "com.hostly.sample.android"
  compileSdk {
    version = release(37) {
      minorApiLevel = 1
    }
  }

  defaultConfig {
    applicationId = "com.hostly.sample.android"
    minSdk = 26
    targetSdk = 37
    versionCode = 1
    versionName = "1.0"
  }
}

kotlin {
  jvmToolchain(21)
}

dependencies {
  implementation(projects.sample)
  implementation(libs.androidx.activity.compose)
}
