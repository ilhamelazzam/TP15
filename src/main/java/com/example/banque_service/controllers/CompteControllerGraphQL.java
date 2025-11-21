package com.example.banque_service.controllers;

import lombok.AllArgsConstructor;
import com.example.banque_service.entities.Compte;
import com.example.banque_service.repositories.CompteRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import java.util.Date;


import java.util.List;
import java.util.Map;


import java.util.List;
import java.util.Map;

@Controller
@AllArgsConstructor
public class CompteControllerGraphQL {

    private final CompteRepository compteRepository;

    @QueryMapping
    public List<Compte> allComptes() {
        return compteRepository.findAll();
    }

    @QueryMapping
    public Compte compteById(@Argument Long id) {
        Compte compte = compteRepository.findById(id).orElse(null);
        if (compte == null)
            throw new RuntimeException(String.format("Compte %s not found", id));
        else
            return compte;
    }

    @MutationMapping
    public Compte saveCompte(@Argument Compte compte) {
        // Si la date n'est pas renseignée, on met la date du jour
        if (compte.getDateCreation() == null) {
            compte.setDateCreation(new Date());
        }
        return compteRepository.save(compte);
    }


    @QueryMapping
    public Map<String, Object> totalSolde() {
        long count = compteRepository.count();
        Double sum = compteRepository.sumSoldes();   // peut être null si aucun compte
        if (sum == null) sum = 0.0;
        double average = count > 0 ? sum / count : 0;

        return Map.of(
                "count", count,
                "sum", sum,
                "average", average
        );
    }
}
