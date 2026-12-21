package ma.rest.spring;

import ma.rest.spring.entities.Client;
import ma.rest.spring.entities.Compte;
import ma.rest.spring.entities.TypeCompte;
import ma.rest.spring.repositories.ClientRepository;
import ma.rest.spring.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import java.util.Date;

@SpringBootApplication
public class MsBanqueApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsBanqueApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository,
                            ClientRepository clientRepository,
                            RepositoryRestConfiguration restConfiguration) {
        return args -> {
            restConfiguration.exposeIdsFor(Compte.class, Client.class);

            Client c1 = clientRepository.save(new Client(null, "Amal", "amal@example.com", null));
            Client c2 = clientRepository.save(new Client(null, "Ali", "ali@example.com", null));

            compteRepository.save(new Compte(null, 9500.0, new Date(), TypeCompte.EPARGNE, c1));
            compteRepository.save(new Compte(null, 4200.0, new Date(), TypeCompte.COURANT, c1));
            compteRepository.save(new Compte(null, 12800.0, new Date(), TypeCompte.EPARGNE, c2));
            compteRepository.save(new Compte(null, 3100.0, new Date(), TypeCompte.COURANT, c2));

            compteRepository.findAll().forEach(c -> System.out.println(c.toString()));
        };
    }
}
