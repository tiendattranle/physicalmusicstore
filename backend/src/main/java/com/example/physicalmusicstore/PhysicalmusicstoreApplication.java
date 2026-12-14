package com.example.physicalmusicstore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class PhysicalmusicstoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(PhysicalmusicstoreApplication.class, args);
	}

	// public static void main(String[] args) {
    //     // BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    //     // String password = "123456";
    //     // String hash = encoder.encode(password);
	// 	SecretKey key = Jwts.SIG.HS256.key().build();
	// 	String secret = Encoders.BASE64.encode(key.getEncoded());

    //     System.out.println(secret);
    // }
}
