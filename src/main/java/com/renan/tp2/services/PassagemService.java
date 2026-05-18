package com.renan.tp2.services;

import com.renan.tp2.dtos.PassagemRequestDTO;
import com.renan.tp2.dtos.PassagemResponseDTO;
import com.renan.tp2.exceptions.AssentoOcupadoException;
import com.renan.tp2.exceptions.PassagemNaoEncontradaException;
import com.renan.tp2.models.Passagem;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class PassagemService {
    private List<Passagem> passagens = new ArrayList<>();
    private Long idCounter = 1L;

    public PassagemService(){
        var passagem1 = new Passagem(idCounter++, "José Lima",1, "Pelotas",
                "Porto Alegre", LocalDate.now(), "PAGO" );
        var passagem2 = new Passagem(idCounter++, "João Lima",2, "Pelotas",
                "Porto Alegre", LocalDate.now(), "PAGO" );
        var passagem3 = new Passagem(idCounter++, "Jair Lima",3, "Pelotas",
                "Porto Alegre", LocalDate.now(), "PAGO" );

        passagens.add(passagem1);
        passagens.add(passagem2);
        passagens.add(passagem3);
    }

    public List<PassagemResponseDTO> listarTodas() {
        return passagens.stream().map(p ->{
            return toResponseDto(p);
        }).toList();
    }

    public Long cadastrar(PassagemRequestDTO request) throws AssentoOcupadoException {
        var novaPassagem = fromRequestDto(request);

        var assentoOcupado = passagens.stream().anyMatch(p -> p.getAssento() == request.assento);
        if (assentoOcupado) {
            throw new AssentoOcupadoException();
        }
        passagens.add(novaPassagem);

        return novaPassagem.getId();
    }

    public PassagemResponseDTO obterPorId(Long id) throws PassagemNaoEncontradaException {
        var passagem = encontrarPassagemPorId(id);

        if(passagem == null){
            throw new PassagemNaoEncontradaException();
        }

        return toResponseDto(passagem);
    }

    public boolean deletar(Long id) throws PassagemNaoEncontradaException {
        if(encontrarPassagemPorId(id) == null){
            throw new PassagemNaoEncontradaException();
        }

        return passagens.removeIf(p -> p.getId().equals(id));
    }

    public List<PassagemResponseDTO> buscarPorDestino(String destino) {
        return passagens.stream()
                .filter(p -> p.getDestino().equals(destino))
                .map(p -> toResponseDto(p)).toList();
    }

    public PassagemResponseDTO atualizar(Long id, PassagemRequestDTO request) throws PassagemNaoEncontradaException {
        var passagemIndex = encontrarPassagemIndexPorId(id);

        if(passagemIndex == null){
            throw new PassagemNaoEncontradaException();
        }

        var passagemAtualizada = fromRequestDto(request);
        passagemAtualizada.setId(id);
        passagens.set(passagemIndex, passagemAtualizada);
        return toResponseDto(passagemAtualizada);
    }

    private Passagem encontrarPassagemPorId(Long id){
        var passagem = passagens.stream().filter(p -> p.getId() == id).findFirst();
        if(passagem.isPresent()) {
            return passagem.get();
        }
        return null;
    }

    private Integer encontrarPassagemIndexPorId(Long id){
        for(var i = 0; i < passagens.size(); i++){
            if(passagens.get(i).getId() == id){
                return  i;
            }
        }
        return null;
    }

    private Passagem fromRequestDto(PassagemRequestDTO request){
        return new Passagem(
                idCounter++,
                request.passageiro,
                request.assento,
                request.origem,
                request.destino,
                request.data,
                "PAGO"
        );
    }

    private PassagemResponseDTO toResponseDto(Passagem passagem){
        var response = new PassagemResponseDTO();
        response.id = passagem.getId();
        response.passageiro = passagem.getPassageiro();
        response.assento = passagem.getAssento();
        response.origem = passagem.getOrigem();
        response.destino = passagem.getDestino();
        response.data = passagem.getData();
        response.status = passagem.getStatus();

        return response;
    }
}
