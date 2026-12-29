
package com.ruan.bancoSangueWeb.model;

/**
 * Model da permissão de acesso ao sistema
 * 
 * @author - Ruan Pereira
 * @since  - 18/12/2023
 */
public class ModelPermissao {
    
    private Integer id;
    private Integer tipo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getTipo() {
        return tipo;
    }

    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }
    
    
}
