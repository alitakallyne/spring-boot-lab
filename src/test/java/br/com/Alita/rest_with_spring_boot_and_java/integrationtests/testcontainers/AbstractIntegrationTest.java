package br.com.Alita.rest_with_spring_boot_and_java.integrationtests.testcontainers;

import org.hibernate.service.spi.Startable;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;
import org.springframework.test.context.ContextConfiguration;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.lifecycle.Startables;

import java.util.Map;
import java.util.stream.Stream;

@ContextConfiguration(initializers = AbstractIntegrationTest.Initializer.class)
public class AbstractIntegrationTest {

   static class Initializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

       static MySQLContainer<?> mysql = new MySQLContainer<>("mysql:latest");

       private static  void startConteiners() {

           Startables.deepStart(Stream.of(mysql)).join();
       }

       private Map<String, Object> createConnectionConfigiration() {
           return Map.of(
                   "spring.datasource.url",mysql.getJdbcUrl(),
                   "spring.datasource.username",mysql.getUsername(),
                   "spring.datasource.password",mysql.getPassword()
           );

       }

       @Override
       public void initialize(ConfigurableApplicationContext applicationContext) {


           startConteiners();

           ConfigurableEnvironment environment = applicationContext.getEnvironment();

           MapPropertySource testconteiners = new MapPropertySource("testconteiners",
                   (Map) createConnectionConfigiration());

           environment.getPropertySources().addFirst(testconteiners);
       }


    }
}
