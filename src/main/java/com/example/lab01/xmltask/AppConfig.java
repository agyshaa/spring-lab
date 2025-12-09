package com.example.lab01.xmltask;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("com.example.lab01.xmltask")
@PropertySource("classpath:application.properties")
@EnableAspectJAutoProxy 
public class AppConfig {
}