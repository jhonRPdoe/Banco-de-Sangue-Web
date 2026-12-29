
package com.ruan.bancoSangueWeb.controller;

import com.ruan.bancoSangueWeb.model.ModelBancoSangue;
import com.ruan.bancoSangueWeb.model.ModelFuncionarioPermissao;
import com.ruan.bancoSangueWeb.persistencia.PersistenciaBancoSangue;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável pelas regras e negócio da tela do banco de sangue
 * 
 * @author - Ruan Pereira
 * @since  - 30/12/2023
 */
public class ControllerBancoSangue {
    
    private PersistenciaBancoSangue persistenciaBancoSangue = new PersistenciaBancoSangue();
    private ModelFuncionarioPermissao funcionarioPermissao = new ModelFuncionarioPermissao();
    
    public final void validaPermissaoUsuario() {    
        if (this.getFuncionarioPermissao().getPermissao().getTipo() == 1) {
        }
    }
    
    /*
     * Atualiza a tabela toda vez que inserida, removida ou alterada alguma informação
     */
    public final List<ModelBancoSangue> getListaBancoSangue(){
        ArrayList<ModelBancoSangue> listaBancoSangue = this.getPersistenciaBancoSangue().selectAll();
        return listaBancoSangue;
    }
    
    /**
     * Realiza a doação da quantidade e do tipo de sangue informado
     * @return boolean
     */
    public ModelBancoSangue cadastrarDoacao(ModelBancoSangue sangue) {
        return this.getPersistenciaBancoSangue().update(sangue, "+");
    }
    
    /**
     * Realiza a doação da quantidade e do tipo de sangue informado
     * @return boolean
     */
    public ModelBancoSangue realizarDoacao(ModelBancoSangue sangue) {
        return this.getPersistenciaBancoSangue().update(sangue, "-");
    }
    
    /**
     * Corrige a pontuação de um número Double e o retorna como String
     * @param numero
     * @return String numeroCorrigido
     */
    private String formataPontuacaoDouble(String numero) {
        String numeroCorrigido;
        if (numero.contains(".")) {
            numeroCorrigido = numero.replace(".", ",");
        } else {
            numeroCorrigido = numero;
        }
        
        return numeroCorrigido;
    }
    
    public ModelBancoSangue getBancoSangue() {
        return new ModelBancoSangue();
    }

    public PersistenciaBancoSangue getPersistenciaBancoSangue() {
        return persistenciaBancoSangue;
    }

    public ModelFuncionarioPermissao getFuncionarioPermissao() {
        return funcionarioPermissao;
    }  
}
