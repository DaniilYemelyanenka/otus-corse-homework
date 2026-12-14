plugins {
    application
}

dependencies {
    implementation(libs.slf4j)
    implementation(libs.slf4japi)
}

application {
    mainClass = "by.yemelyanenko.Main"
}