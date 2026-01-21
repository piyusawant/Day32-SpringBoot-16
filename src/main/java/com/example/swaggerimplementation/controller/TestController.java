package com.example.swaggerimplementation.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController
{
    @GetMapping("/secure")
    @Operation(
            summary = "Secured endpoint",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public String secureApi()
    {
        return "You are Authenticated";
    }
}
