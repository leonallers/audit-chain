package de.leonallers.auditchain;

import org.springframework.boot.SpringApplication;

public class TestAuditChainApplication {

    public static void main(String[] args) {
        SpringApplication.from(AuditChainApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
