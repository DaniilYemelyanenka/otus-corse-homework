plugins {
    application
    alias(libs.plugins.shadow)
}

dependencies {
    implementation(libs.logger)

    testImplementation("org.assertj:assertj-core:4.0.0-M1")
    testImplementation("org.mockito:mockito-core:5.23.0")
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    mainClass = "by.yemelyanenko.Homework"
}

tasks.test {
    useJUnitPlatform()
}
