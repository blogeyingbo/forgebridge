package com.universal.forge.forgebridge;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author BOLAJI-OGEYINGBO
 */


import com.universal.forge.forgebridge.services.AuthourizationService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;



 
//@ComponentScan({"com.universal.forge.forgebridge.pojo", "com.universal.forge.forgebridge.dai" 
 //                    ,"com.universal.forge.forgebridge.services","com.universal.forge.forgebridge.controller"}) 
@SpringBootApplication
public class SpringMainApplication {

    
    
	public static void main(String[] args) {
		SpringApplication.run(SpringMainApplication.class, args);
              //  AuthourizationService  authService  = new  AuthourizationService(false);
	}
        
        
       /**** 
        @Bean
        public CommandLineRunner commandLineRunner(ApplicationContext ctx) {
            return args -> {

                System.out.println("Let's inspect the beans provided by Spring Boot:");

                String[] beanNames = ctx.getBeanDefinitionNames();
                Arrays.sort(beanNames);
                for (String beanName : beanNames) {
                    System.out.println(beanName);
                }

            };
        }
        ****/

}

