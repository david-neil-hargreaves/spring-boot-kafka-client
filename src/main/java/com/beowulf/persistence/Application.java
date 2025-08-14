package com.beowulf.persistence;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories("com.beowulf.repository")
@EntityScan("com.beowulf.model")
@SpringBootApplication
public class Application {

}