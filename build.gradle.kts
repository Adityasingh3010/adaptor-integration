plugins {
	java
	id("org.springframework.boot") version "3.5.6"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.aditya"
version = "0.0.1-SNAPSHOT"
description = "Demo project for Spring Boot"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(25)
	}
}

repositories {
    mavenCentral()
}

dependencies {
    // Spring Boot Web Services (for SOAP)
    implementation("org.springframework.boot:spring-boot-starter-web-services")

    // Spring Boot Web (for REST client)
    implementation("org.springframework.boot:spring-boot-starter-web")

    // JAXB for XML binding
//    implementation("jakarta.xml.bind:jakarta.xml.bind-api:4.0.0")
//    implementation("com.sun.xml.bind:jaxb-impl:4.0.0")

    // WSDL generation
    implementation("wsdl4j:wsdl4j:1.6.3")

    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
}

tasks.withType<Test> {
	useJUnitPlatform()
}
