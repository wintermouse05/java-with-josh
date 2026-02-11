package com.example.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.web.servlet.function.HandlerFunction;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

import java.util.Map;
import java.util.TimeZone;

import static io.micrometer.core.ipc.http.HttpSender.Request.build;
import static org.springframework.web.servlet.function.RouterFunctions.route;
import static org.springframework.web.servlet.function.ServerResponse.ok;

@SpringBootApplication
public class ServiceApplication {

    public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
        SpringApplication.run(ServiceApplication.class, args);
    }

    @Bean
    RouterFunction<ServerResponse> myRoutes(CustomerRepository repository) {
        return route ()
                .GET("/customers", __ -> ok().body(repository.findAll()))
                .GET("/hello", __ -> ok().body(Map.of("message", "Hello World")))
        .build();
    }
}

record Customer(int id, String name) {

}

interface CustomerRepository extends ListCrudRepository<Customer, Integer> {
}