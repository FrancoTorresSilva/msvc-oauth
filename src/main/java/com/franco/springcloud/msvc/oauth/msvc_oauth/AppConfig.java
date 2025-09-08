package com.franco.springcloud.msvc.oauth.msvc_oauth;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.client.loadbalancer.reactive.ReactorLoadBalancerExchangeFilterFunction;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class AppConfig {


    @Bean
    WebClient webcBuilder(WebClient.Builder webClientBuilder, 
            ReactorLoadBalancerExchangeFilterFunction lbFunction) {
        return webClientBuilder
        .baseUrl("http://mscv-users")
        .filter(lbFunction)
        .build();
    }
    /* @Bean
    @LoadBalanced
    WebClient.Builder webcBuilder() {
        return WebClient.builder().baseUrl("http://mscv-users");
    } */
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
