package com.dest1.GTA_VI.controllers;

import com.dest1.GTA_VI.entities.GTAVI;
import com.dest1.GTA_VI.repositories.GTAVIRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gta")
public class GTAVIController {

   @Autowired
   GTAVIRepository repository;

   @PostMapping
   public GTAVI criar(@RequestBody GTAVI gta) {
      return repository.save(gta);
   }

   @GetMapping
   public List<GTAVI> mostrar(){
       return repository.findAll();
   }

   @DeleteMapping("/{id}")
   public String deletar(@PathVariable int id){
      repository.deleteById(id);
      return "Deletado com sucesso!";
   }

   @PutMapping ("/{id}")
   public GTAVI alterar(@PathVariable int id, @RequestBody GTAVI g){
      GTAVI gta = repository.getReferenceById(id);
      gta.setPersonagem(g.getPersonagem());
      gta.setArma(g.getArma());
      gta.setMissao(g.getMissao());
      gta.setVeiculo(g.getVeiculo());
      return gta;
   }

}