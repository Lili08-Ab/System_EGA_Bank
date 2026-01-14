package org.example.systeme_gestion_ega.controller;

import lombok.RequiredArgsConstructor;
import org.example.systeme_gestion_ega.Enums.TypeCompte;
import org.example.systeme_gestion_ega.Model.Compte;
import org.example.systeme_gestion_ega.Service.CompteService;
import org.springframework.http.ResponseEntity; // Import manquant ajouté
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/comptes")
@RequiredArgsConstructor
public class CompteController {

    private final CompteService compteService;

    @PostMapping("/ouvrir")
    @PreAuthorize("hasAuthority('GESTIONNAIRE')")
    public ResponseEntity<Compte> ouvrirCompte(@RequestParam String clientCode, @RequestParam TypeCompte type) {
        return ResponseEntity.ok(compteService.ouvrirCompte(clientCode, type));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('GESTIONNAIRE', 'ADMIN', 'CAISSIERE')")
    public ResponseEntity<Compte> chercherCompte(@PathVariable Long id) {
        return ResponseEntity.ok(compteService.trouverCompteParId(id));
    }

    // On garde uniquement le PUT pour la désactivation (plus sémantique)
    @PutMapping("/{id}/desactiver")
    @PreAuthorize("hasAnyAuthority('GESTIONNAIRE', 'ADMIN')")
    public ResponseEntity<?> desactiver(@PathVariable Long id) {
        try {
            String message = compteService.desactiverCompte(id);
            // On renvoie un petit JSON pour que ce soit propre dans Swagger
            return ResponseEntity.ok(Map.of(
                    "statut", "OK",
                    "message", message
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "statut", "ERREUR",
                    "message", e.getMessage()
            ));
        }
    }
}