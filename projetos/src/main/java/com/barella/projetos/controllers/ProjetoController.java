package com.barella.projetos.controllers;

import com.barella.projetos.models.ProjetoModel;
import com.barella.projetos.services.ProjetoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/projetos")
public class ProjetoController {
    @Autowired
    private ProjetoService projetoService;

    @GetMapping
    public ResponseEntity<List<ProjetoModel>> listarProjetos(){
        List<ProjetoModel> request = projetoService.listarProjetos();
        return ResponseEntity.ok().body(request);
    }
    @GetMapping(path = "/{id}")
    public ResponseEntity<ProjetoModel> buscarProjeto(@PathVariable Long id){
        ProjetoModel request = projetoService.buscarProjeto(id);
        return ResponseEntity.ok().body(request);
    }

    @PostMapping
    public ResponseEntity<ProjetoModel> criarProjeto(@RequestBody ProjetoModel projetoModel){
        ProjetoModel request = projetoService.criarProjeto(projetoModel);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/projetos/{id}")
                .buildAndExpand(request.getId())
                .toUri();
        return ResponseEntity.created(uri).body(request);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> excluirProjeto(@PathVariable Long id){
        projetoService.excluirProjeto(id);
        return ResponseEntity.noContent().build();
    }
}
