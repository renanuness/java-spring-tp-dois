package com.renan.tp2.dtos;

import java.time.LocalDate;

public class PassagemResponseDTO {
    public Long id;
    public String passageiro;
    public Integer assento;
    public String origem;
    public String destino;
    public LocalDate data;
    public String status;
}