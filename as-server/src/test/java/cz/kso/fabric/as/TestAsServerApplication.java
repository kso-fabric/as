package cz.kso.fabric.as;

import org.springframework.boot.SpringApplication;

public class TestAsServerApplication {

    public static void main(String[] args) {
        SpringApplication.from(AsServerApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
