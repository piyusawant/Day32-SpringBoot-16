package com.example.swaggerimplementation.controller;

import com.example.swaggerimplementation.model.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController
{
    @GetMapping("/{id}")
    @Operation(
            summary = "Get User By ID",
            description = "Fetch User details using user ID",
            responses = {
                    @ApiResponse(responseCode = "200",
                    description = "User Found"),
                    @ApiResponse(responseCode = "404",
                    description = "User Not Found")
            }
    )
    public User getUser(
            @Parameter(
                    description = "User ID",
                    example = "101",
                    required = true
            )
            @PathVariable Long id)
    {
        return new User(id, "Priyanka");
    }
    @PostMapping
    public User createUser(@RequestBody User user)
    {
        return user;
    }
}
