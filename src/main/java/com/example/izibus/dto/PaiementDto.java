package com.example.izibus.dto;

import com.example.izibus.entities.Reservation;
import lombok.*;



@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaiementDto {
    private Long id;
    private Long reservationId;
    private double montant;
    private String modePaiement;

}
