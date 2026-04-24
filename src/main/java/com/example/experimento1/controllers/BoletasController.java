package com.example.experimento1.controllers;

import com.example.experimento1.entities.BoletaRequest;
import com.example.experimento1.entities.BoletaResponse;
import com.example.experimento1.services.BoletasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController




public class BoletasController {

    @Autowired
    private BoletasService boletasService;

    @PostMapping("/calcular-neto")
    public ResponseEntity<?> calcularNeto(@RequestBody BoletaRequest request){
        if(request.getValor() <= 0){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        double resultado = boletasService.calcularNeto(request.getValor());
        BoletaResponse response = new BoletaResponse(request.getValor(), (int) resultado );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/calcular-bruto")
    public ResponseEntity<?> calcularBruto(@RequestBody BoletaRequest request){
        return null;
    }
}
