import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
  alias(libs.plugins.kotlinMultiplatform)
  alias(libs.plugins.androidKotlinMultiplatformLibrary)
  alias(libs.plugins.jetbrainsCompose)
  alias(libs.plugins.composeCompiler)
}

kotlin {
  jvmToolchain(21)

  android {
    namespace = "com.hostly.sample.screens"
    compileSdk {
      version = release(37) {
        minorApiLevel = 1
      }
    }
    minSdk = 26
  }

  jvm()

  listOf(
    iosArm64(),
    iosSimulatorArm64(),
  ).forEach { target ->
    target.binaries.framework {
      baseName = "Sample"
      isStatic = true
    }
  }

  sourceSets {
    commonMain.dependencies {
      api(projects.designSystem)
    }

    commonTest.dependencies {
      implementation(libs.kotlin.test)
    }

    jvmMain.dependencies {
      implementation(compose.desktop.currentOs)
      implementation(libs.kotlinx.coroutines.swing)
    }

    jvmTest.dependencies {
      implementation(compose.desktop.currentOs)
      implementation(libs.compose.ui.test)
    }
  }
}

compose.desktop {
  application {
    mainClass = "com.hostly.sample.MainKt"

    nativeDistributions {
      targetFormats(TargetFormat.Dmg)
      packageName = "DesignSystemSample"
      packageVersion = "1.0.0"
    }
  }
}
