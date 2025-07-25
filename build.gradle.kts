plugins {
    java
    alias(libs.plugins.spring.boot) apply false
    alias(libs.plugins.spring.dependency.management) apply false
    alias(libs.plugins.lombok)
    alias(libs.plugins.spotless)
}

allprojects {
    group = "dev.hnvas"
    version = "0.0.1-SNAPSHOT"

    repositories {
        mavenCentral()
    }
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "io.freefair.lombok")
    apply(plugin = "org.springframework.boot")
    apply(plugin = "io.spring.dependency-management")
    apply(plugin = "com.diffplug.spotless")

    java {
        toolchain {
            languageVersion = JavaLanguageVersion.of(21)
        }
    }

    dependencies {
        implementation(rootProject.libs.commons.lang)
        implementation(rootProject.libs.commons.collections)

        testImplementation(platform(rootProject.libs.junit.bom))
        testImplementation("org.junit.jupiter:junit-jupiter")
    }

    configurations {
        compileOnly {
            extendsFrom(configurations.annotationProcessor.get())
        }
    }

    tasks.withType<Test> {
        useJUnitPlatform()
    }

    tasks.named("build") {
        dependsOn("spotlessCheck")
    }

    spotless {
        java {
            googleJavaFormat()
            importOrder("java", "javax", "org", "com", "io", "net")
            trimTrailingWhitespace()
            endWithNewline()
        }
    }
}


