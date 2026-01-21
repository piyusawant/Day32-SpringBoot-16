package com.example.swaggerimplementation.config;


import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
             title = "User MAnagement API",
             version = "1.0",
             description = "API for managing users"
        ),
        servers = {
                @Server(url = "http://localhost:8080",
                description = "Local"),
                @Server(url = "http://api.myapp.com",
                description = "Production")
        }
)
public class OpenApiConfig
{


}
