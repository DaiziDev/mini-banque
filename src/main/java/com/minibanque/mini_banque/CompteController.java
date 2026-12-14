package com.minibanque.mini_banque;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/comptes")
public class CompteController {
    @PostMapping
    public CompteResponse creer(@RequestBody CompteRequest request) {
        return new CompteResponse(1, request.titulaire());
    }
}
