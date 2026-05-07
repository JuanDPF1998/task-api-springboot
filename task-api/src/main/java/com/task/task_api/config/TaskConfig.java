package com.task.task_api.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class TaskConfig implements WebMvcConfigurer {
    public void addCorsMappings(CorsRegistry registry){
        registry.addMapping("/**") // Aplica a todos los endpoints
        .allowedOrigins("http://localhost:4200") //Origen de Angular
                .allowedMethods("GET", "POST", "DELETE", "PATCH", "PUT")//Métodos HTTP permitidos
                .allowedHeaders("*")  // Todas las cabeceras
                .allowCredentials(true); // Permite cookies/autenticación
    }
}
