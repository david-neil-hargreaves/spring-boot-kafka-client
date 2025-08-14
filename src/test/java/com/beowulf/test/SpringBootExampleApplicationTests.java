package com.beowulf.test;

import com.beowulf.configuration.SecurityConfiguration;
import com.beowulf.SpringBootKafkaClientApplication;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

@SpringBootTest
@ContextConfiguration(classes = {SpringBootKafkaClientApplication.class, SecurityConfiguration.class})
class SpringBootExampleApplicationTests {

    @Test
    void contextLoads() {
    }

}
