package com.FinanceDashboardSystem.FinanceDashboardSystem.Auth;

import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.Authentication.LoginDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.Authentication.RegisterDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class AuthController {
    private  final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDTO request){
        return ResponseEntity.ok(authService.login(request));
    }
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterDTO request) {
        return ResponseEntity.ok(authService.register(request));
    }
}
