package com.barella.projetos.services;

import com.barella.projetos.models.ProjetoModel;
import com.barella.projetos.repositories.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjetoService {
    @Autowired
    private ProjetoRepository projetoRepository;

    //DELETE
    public void excluirProjeto(Long id){
        projetoRepository.deleteById(id);
    }

    //POST
    public ProjetoModel criarProjeto(ProjetoModel projetoModel){
        return projetoRepository.save(projetoModel);
    }

    //LIST
    public List<ProjetoModel> listarProjetos(){
        return projetoRepository.findAll();
    }

    //GET POR ID
    public ProjetoModel buscarProjeto(Long id){
        return projetoRepository.findById(id).get();
    }
}
