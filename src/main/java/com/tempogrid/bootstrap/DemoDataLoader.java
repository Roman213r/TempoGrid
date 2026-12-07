package com.tempogrid.bootstrap;

import com.tempogrid.service.ProcessRegistry;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoDataLoader implements CommandLineRunner {

    private final ProcessRegistry registry;

    public DemoDataLoader(ProcessRegistry registry) {
        this.registry = registry;
    }

    @Override
    public void run(String... args) {
        registry.register("Оформлення замовлень", 9);
        registry.register("Антифрод перевірка", 8);
        registry.register("Email-нотифікації", 4);
    }
}