package com.example.experimento1.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor


public class BoletaResponse implements Serializable {
    private int valorBruto;
    private int valorLiquido;

}
