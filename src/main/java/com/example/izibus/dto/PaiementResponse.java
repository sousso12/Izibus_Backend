package com.example.izibus.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaiementResponse {
    private Long id;
    private Long reservationId;
    private String nomCompagnie;
    private double montant;
    private String modePaiement;
    private LocalDate createDate;

}
