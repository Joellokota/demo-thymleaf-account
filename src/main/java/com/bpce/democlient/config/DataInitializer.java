package com.bpce.democlient.config;

import com.bpce.democlient.model.Account;
import com.bpce.democlient.model.Client;
import com.bpce.democlient.repository.AccountRepository;
import com.bpce.democlient.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(ClientRepository clientRepository, AccountRepository accountRepository) {
        return args -> {
            // Create clients
            Client client1 = new Client();
            client1.setNom("John Doe");
            client1.setMatricule("MAT001");
            client1.setEmail("john.doe@example.com");
            client1.setPhone("123-456-7890");
            clientRepository.save(client1);

            Client client2 = new Client();
            client2.setNom("Jane Smith");
            client2.setMatricule("MAT002");
            client2.setEmail("jane.smith@example.com");
            client2.setPhone("987-654-3210");
            clientRepository.save(client2);

            // Create accounts
            Account account1 = new Account();
            account1.setLibelle("Compte Courant");
            account1.setNumero("123456789");
            account1.setRib("FR76123456789");
            account1.setClient(client1);
            accountRepository.save(account1);

            Account account2 = new Account();
            account2.setLibelle("Compte Épargne");
            account2.setNumero("987654321");
            account2.setRib("FR76987654321");
            account2.setClient(client1);
            accountRepository.save(account2);

            Account account3 = new Account();
            account3.setLibelle("Compte Courant");
            account3.setNumero("456789123");
            account3.setRib("FR76456789123");
            account3.setClient(client2);
            accountRepository.save(account3);
        };
    }
}
