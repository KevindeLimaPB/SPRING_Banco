package com.banco.sistema.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Conta-bancaria")
public class Conta {

    @Id  
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    @PositiveOrZero(message = "O saldo não pode ser negativo")//verifica se o saldo é zero
    private double saldo;    

    @NotNull
    private String numeroConta;

    public Conta(double saldo, String numeroConta){
        this.saldo = saldo;
        this.numeroConta = numeroConta;
    }

    public double getSaldo(){return saldo;}
    public void setSaldo(double saldo){this.saldo = saldo;}

    public String getNumeroConta(){return numeroConta;}
    public void setNumeroConta(String numeroConta){this.numeroConta = numeroConta;}
}
