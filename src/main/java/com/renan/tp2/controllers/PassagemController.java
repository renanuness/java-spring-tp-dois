package com.renan.tp2.controllers;

import com.renan.tp2.dtos.PassagemRequestDTO;
import com.renan.tp2.dtos.PassagemResponseDTO;
import com.renan.tp2.exceptions.CustomException;
import com.renan.tp2.services.PassagemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@Controller
@RequestMapping("/passagens")
public class PassagemController {
    @Autowired
    private PassagemService service;

    @GetMapping
    public ResponseEntity<List<PassagemResponseDTO>> listarPassagens(){
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity obterPassagemPorId(@PathVariable Long id){
        try{
            var passagem = service.obterPorId(id);
            return ResponseEntity.ok(passagem);
        }catch (CustomException e){
            return ResponseEntity.status(e.getStatusCode()).body(e.getMessage());
        }
    }

    @GetMapping("/busca")
    public ResponseEntity buscarPorDestino(@RequestParam String destino){
        var passagens = service.buscarPorDestino(destino);

        if(passagens.size() == 0){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(passagens);
    }

    @PostMapping
    public ResponseEntity cadastrarPassagem(@RequestBody PassagemRequestDTO request){
        try {
            var idPassagem = service.cadastrar(request);
            return ResponseEntity.created(new URI("/passagens/"+idPassagem)).build();
        } catch (CustomException e) {
            return ResponseEntity.status(e.getStatusCode()).body(e.getMessage());
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity atualizarPassagem(@PathVariable Long id, @RequestBody PassagemRequestDTO request){
        try{
            var passagemAtualizada = service.atualizar(id, request);
            return ResponseEntity.ok(passagemAtualizada);
        }catch (CustomException e){
            return ResponseEntity.status(e.getStatusCode()).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deletarPassagem(@PathVariable Long id){
        try{
            service.deletar(id);
            return ResponseEntity.noContent().build();
        }catch (CustomException e){
            return ResponseEntity.status(e.getStatusCode()).body(e.getMessage());
        }
    }
}
