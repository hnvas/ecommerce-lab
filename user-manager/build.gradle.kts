dependencies {
    //Web
    implementation("org.springframework.boot:spring-boot-starter-webflux")

    //Database
    implementation("org.springframework.boot:spring-boot-starter-data-r2dbc")
    implementation("org.springframework:spring-jdbc")
    runtimeOnly("org.postgresql:postgresql")
    runtimeOnly("org.postgresql:r2dbc-postgresql")
    implementation("org.flywaydb:flyway-core")
    implementation("org.flywaydb:flyway-database-postgresql")

    //Observability
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("io.micrometer:micrometer-registry-prometheus")

    //Development
    implementation("org.jetbrains:annotations:24.0.0")
    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    developmentOnly("org.springframework.boot:spring-boot-docker-compose")

    //Tests
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.boot:spring-boot-testcontainers")
    testImplementation("io.projectreactor:reactor-test")
    testImplementation("org.testcontainers:junit-jupiter")
    testImplementation(rootProject.libs.mockito)
    testImplementation("org.testcontainers:postgresql")
    testImplementation("org.testcontainers:r2dbc")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
    useJUnitPlatform()
    val mockitoAgent = configurations.testRuntimeClasspath.get().find {
        it.name.contains("mockito-core")
    }
    jvmArgs = listOf("-javaagent:${mockitoAgent!!.absolutePath}")
}

tasks.register<Test>("integrationTests") {
    group = "verification"
    useJUnitPlatform {
        includeTags("integrationTest")
    }
}

tasks.named<Test>("test") {
    group = "verification"
    useJUnitPlatform {
        excludeTags("integrationTest")
    }
}