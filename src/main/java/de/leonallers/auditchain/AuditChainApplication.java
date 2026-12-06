package de.leonallers.auditchain;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan
public class AuditChainApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuditChainApplication.class, args);
    }

}
