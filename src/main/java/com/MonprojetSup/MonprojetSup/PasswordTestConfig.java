package com.MonprojetSup.MonprojetSup;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordTestConfig {

    @Bean
    public CommandLineRunner testPasswordEncoding(PasswordEncoder encoder) {
        return args -> {
            System.out.println("\n╔══════════════════════════════════════════════════════════════════╗");
            System.out.println("║            TEST D'ENCODAGE DE MOT DE PASSE                       ║");
            System.out.println("╚══════════════════════════════════════════════════════════════════╝");

            String plainPassword = "admin123";
            String storedHash = "$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBaLFQpFyPGxkO";

            // Test 1: Encoder le mot de passe
            String newHash = encoder.encode(plainPassword);
            System.out.println("\n📝 Mot de passe en clair: " + plainPassword);
            System.out.println("🔐 Nouveau hash généré:   " + newHash);
            System.out.println("🗄️  Hash stocké en base:   " + storedHash);

            // Test 2: Vérifier si le mot de passe correspond au hash stocké
            boolean matches = encoder.matches(plainPassword, storedHash);
            System.out.println("\n✅ Le mot de passe 'admin123' correspond au hash stocké ? " + matches);

            // Test 3: Vérifier avec le nouveau hash
            boolean matchesNew = encoder.matches(plainPassword, newHash);
            System.out.println("✅ Le mot de passe 'admin123' correspond au nouveau hash ? " + matchesNew);

            // Test 4: Générer plusieurs hashes pour montrer qu'ils sont différents
            System.out.println("\n🔄 Génération de 3 nouveaux hashes pour 'admin123':");
            for (int i = 1; i <= 3; i++) {
                System.out.println("   Hash " + i + ": " + encoder.encode(plainPassword));
            }

            System.out.println("\n╔══════════════════════════════════════════════════════════════════╗");
            System.out.println("║  RECOMMANDATION: Si matches = false, utilisez le nouveau hash   ║");
            System.out.println("╚══════════════════════════════════════════════════════════════════╝\n");
        };
    }
}

