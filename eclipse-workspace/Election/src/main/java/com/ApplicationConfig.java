package com;
import java.util.ArrayList;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import com.spring.model.Candidate;

//Use appropriate annotation
@Configuration
@ComponentScan(basePackages = "com.spring")
@PropertySource("totalVotes.properties")
public class ApplicationConfig