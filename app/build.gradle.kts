plugins {
    id("com.android.application")
}

android {
    namespace = "cn.wangxinghao.homeworkgrader"
    compileSdk = 35

    defaultConfig {
        applicationId = "cn.wangxinghao.homeworkgrader"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("com.google.mlkit:text-recognition-chinese:16.0.1")
}
