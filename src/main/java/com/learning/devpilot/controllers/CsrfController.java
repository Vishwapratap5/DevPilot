package com.learning.devpilot.controllers;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class CsrfController {

    @GetMapping("/csrf")
    public CsrfToken csrf(
            @RequestAttribute("_csrf") CsrfToken csrfToken) {
        return csrfToken;
    }
}