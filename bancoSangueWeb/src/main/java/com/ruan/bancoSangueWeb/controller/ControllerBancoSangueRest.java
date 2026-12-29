
package com.ruan.bancoSangueWeb.controller;

import com.ruan.bancoSangueWeb.model.ModelBancoSangue;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author ruang
 */
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("bancosangue")
public class ControllerBancoSangueRest {
    
//    @Autowired 
//    AnaliseService analiseService;
    ControllerBancoSangue controllerBancoSangue = new ControllerBancoSangue();
    
    @GetMapping("/listar")
    public ResponseEntity<List> getAllSangues() {
        List<ModelBancoSangue> sangues = controllerBancoSangue.getListaBancoSangue(); 
        return new ResponseEntity<>(sangues, HttpStatus.OK); 
    }
    
//    @GetMapping("/pesquisar/{id}") 
//    public ResponseEntity<Analise> getSangueById(@PathVariable Integer id) { 
//        Analise analise = analiseService.getAnaliseId(id); 
//        return new ResponseEntity<>(analise, HttpStatus.OK); 
//    }
    
//    @PostMapping("/adicionar")
//    public ResponseEntity<Analise> addAnalise(@RequestBody Analise analise) {
//        var novaAnalise = analiseService.inserirAnalise(analise); 
//        return new ResponseEntity<>(novaAnalise, HttpStatus.CREATED); 
//    }
    
    @PutMapping("/adicionar")
    public ResponseEntity<ModelBancoSangue> cadastrarDoacao(@RequestBody ModelBancoSangue sangue) {
        var sangueAtualizado = controllerBancoSangue.cadastrarDoacao(sangue); 
        return new ResponseEntity<>(sangueAtualizado, HttpStatus.OK);  
    }
    
    @PutMapping("/doar")
    public ResponseEntity deletarAnalise(@RequestBody ModelBancoSangue sangue) {
        var sangueAtualizado = controllerBancoSangue.realizarDoacao(sangue); 
        return new ResponseEntity<>(sangueAtualizado, HttpStatus.OK);
    }
    
//    @GetMapping("/pesquisar-idFilme/{idFilme}") 
//    public ResponseEntity<List> getAllAnalisesByFilme(@PathVariable int idFilme) { 
//        Filme filme = new Filme();
//        filme.setId(idFilme);
//        List<Analise> analises = analiseService.getAnaliseByFilme(filme); 
//        return new ResponseEntity<>(analises, HttpStatus.OK); 
//    }
}
