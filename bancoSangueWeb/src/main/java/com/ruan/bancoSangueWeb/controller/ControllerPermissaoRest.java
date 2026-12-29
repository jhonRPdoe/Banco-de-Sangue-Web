
package com.ruan.bancoSangueWeb.controller;

import com.ruan.bancoSangueWeb.model.ModelFuncionario;
import com.ruan.bancoSangueWeb.model.ModelFuncionarioPermissao;
import com.ruan.bancoSangueWeb.model.ModelPermissao;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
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
@RequestMapping("permissao")
public class ControllerPermissaoRest {
    
//    @Autowired 
//    AnaliseService analiseService;
    ControllerPermissoes controllerPermissao = new ControllerPermissoes();
    
    @GetMapping("/listar")
    public ResponseEntity<List> getAllFuncionarios() {
        List<ModelFuncionarioPermissao> funcionarios = controllerPermissao.getListaFuncionarios(); 
        return new ResponseEntity<>(funcionarios, HttpStatus.OK); 
    }
    
//    @GetMapping("/pesquisar/{id}") 
//    public ResponseEntity<Analise> getAnaliseById(@PathVariable Integer id) { 
//        Analise analise = analiseService.getAnaliseId(id); 
//        return new ResponseEntity<>(analise, HttpStatus.OK); 
//    }
    
    @PostMapping("/adicionar/{idPermissao}")
    public ResponseEntity<ModelFuncionarioPermissao> addFuncionario(@PathVariable int idPermissao, @RequestBody ModelFuncionario funcionario) {
        var novoFuncionario = controllerPermissao.cadastrar(funcionario, idPermissao); 
        return new ResponseEntity<>(novoFuncionario, HttpStatus.CREATED); 
    }
    
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<ModelFuncionarioPermissao> atualizarFuncionario(@PathVariable int id, @RequestBody ModelFuncionario funcionario, @RequestBody ModelPermissao permissao) {
        var funcionarioAtualizado = controllerPermissao.alterar(id, funcionario, permissao); 
        return new ResponseEntity<>(funcionarioAtualizado, HttpStatus.OK);  
    }
    
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity deletarFuncionario(@PathVariable int id) {
        controllerPermissao.excluir(id); 
        return new ResponseEntity<>(HttpStatus.OK);
    }
    
//    @GetMapping("/pesquisar-idFilme/{idFilme}") 
//    public ResponseEntity<List> getAllAnalisesByFilme(@PathVariable int idFilme) { 
//        Filme filme = new Filme();
//        filme.setId(idFilme);
//        List<Analise> analises = analiseService.getAnaliseByFilme(filme); 
//        return new ResponseEntity<>(analises, HttpStatus.OK); 
//    }
}
