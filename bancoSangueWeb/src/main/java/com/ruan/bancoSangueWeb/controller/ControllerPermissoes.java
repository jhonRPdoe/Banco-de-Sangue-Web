
package com.ruan.bancoSangueWeb.controller;

import com.ruan.bancoSangueWeb.model.ModelFuncionario;
import com.ruan.bancoSangueWeb.model.ModelFuncionarioPermissao;
import com.ruan.bancoSangueWeb.model.ModelPermissao;
import com.ruan.bancoSangueWeb.persistencia.PersistenciaFuncionario;
import com.ruan.bancoSangueWeb.persistencia.PersistenciaFuncionarioPermissao;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Classe responsável pelas regras e negócio da tela de FuncionárioPermissão
 * 
 * @author - Ruan Pereira
 * @since  - 21/12/2023
 */
public class ControllerPermissoes {

    private PersistenciaFuncionarioPermissao persistenciaFuncionarioPermissao = new PersistenciaFuncionarioPermissao();
    private PersistenciaFuncionario persistenciaFuncionario = new PersistenciaFuncionario();

    /*
     * Atualiza a tabela toda vez que inserida, removida ou alterada alguma informação
     */
    public final List<ModelFuncionarioPermissao> getListaFuncionarios(){
        List<ModelFuncionarioPermissao> listaFuncionarioPermissao = this.getPersistenciaFuncionarioPermissao().selectAll();
        return listaFuncionarioPermissao;
    }
    
    /**
     * Executa a exclusão do registro selecionado
     */
    public void excluir(int id) {
        if (this.getPersistenciaFuncionarioPermissao().delete(id)) {
            this.getPersistenciaFuncionario().delete(id);
        }
    }
                
    
    /**
     * Realiza o cadastro do funcionário e seu nivel de permissão no banco de dados
     * @return boolean retorno
     */
    public ModelFuncionarioPermissao cadastrar(ModelFuncionario funcionario, int idPermissao) {
        ModelFuncionarioPermissao retorno = null;
        if (this.cadastrarFuncionario(funcionario)) {
            retorno = this.cadastrarFuncionarioPermissao(funcionario, idPermissao);
        }
        return retorno;
    }
    
    /**
     * Cadastra o nivel de permissão do usuário
     * @return boolean retorno
     */
    public ModelFuncionarioPermissao cadastrarFuncionarioPermissao(ModelFuncionario funcionario, int idPermissao) {
        ModelFuncionarioPermissao funcionarioPermissao = this.getFuncionarioPermissao();
        funcionarioPermissao.setFuncionario(this.getPersistenciaFuncionario().selectByNomeAndCpf(funcionario.getNome(), funcionario.getCpf()));
        funcionarioPermissao.setPermissao(new ModelPermissao());
        funcionarioPermissao.getPermissao().setId(idPermissao);

        return this.getPersistenciaFuncionarioPermissao().insert(funcionarioPermissao);
    }
    
    /**
     * Cadastra as informações do funcionário no banco
     * @return boolean retorno
     */
    private boolean cadastrarFuncionario(ModelFuncionario funcionario) {
        return this.getPersistenciaFuncionario().insert(funcionario);
    }
    
    /**
     * Altera o cadastro do funcionário e seu nivel de permissão no banco de dados
     * @return boolean retorno
     */
    public ModelFuncionarioPermissao alterar(int id, ModelFuncionario funcionario, ModelPermissao permissao) {
        ModelFuncionarioPermissao retorno = null;
        if (this.alterarFuncionario(id, funcionario)) {
            retorno = this.alterarFuncionarioPermissao(id, funcionario, permissao);
        }
        
        return retorno;
    }
    
    /**
     * Altera o nivel de permissão do usuário
     * @return boolean retorno
     */
    public ModelFuncionarioPermissao alterarFuncionarioPermissao(int id, ModelFuncionario funcionario, ModelPermissao permissao) {
        ModelFuncionarioPermissao funcionarioPermissao = this.getPersistenciaFuncionarioPermissao().selectByFuncionarioId(id);
        funcionarioPermissao.getPermissao().setId(permissao.getId());
        return this.getPersistenciaFuncionarioPermissao().update(funcionarioPermissao);
    }
    
    /**
     * Altera as informações do funcionário no banco
     * @return boolean retorno
     */
    private boolean alterarFuncionario(int id, ModelFuncionario funcionario) {
        funcionario.setId(id);
        return this.getPersistenciaFuncionario().update(funcionario);
    }
    
//    private ModelFuncionario buscaFuncionarioAdicionado() {
//        return this.getPersistenciaFuncionario().selectByCpf(this.getFuncionario().getCpf());
//    }
    
    /**
     * Retorna o cpf formatado com os caracteres especiais padrões
     * 
     * @return String cpfMontado
     */
    private String montaCpf(String cpf) {
        String cpfMontado = trataDados.adicionaCaracteres(cpf, ".", 3);
        cpfMontado = trataDados.adicionaCaracteres(cpfMontado, ".", 7);
        cpfMontado = trataDados.adicionaCaracteres(cpfMontado, "-", 11);
        
        return cpfMontado;
    }
    
    /**
     * Executa a busca dos dados do funcionário selecionado
     * @return ModelFuncionarioPermissao funcionarioPermissao
     */
//    protected ModelFuncionarioPermissao buscaFuncionario() {
//        int indiceRegistro = this.getTelaPermissoes().getTableFuncionarios().getSelectedRow();
//        ModelFuncionarioPermissao funcionarioPermissao = this.getFuncionarioPermissao();
//        funcionarioPermissao = this.getPersistenciaFuncionarioPermissao().select(this.getTelaPermissoes().getTableFuncionarios().getValueAt(indiceRegistro, 0).toString());
//        return funcionarioPermissao;
//    }
    
    public String PermissaoUsuario(Integer codigoPermissao) {
        String permissao = "Administrador";
        switch (codigoPermissao) {
            case 1 -> {
                permissao = "Comum";
            }
            case 2 -> {
                permissao = "Especial";
            }
        }
        return permissao;
    }


    public ModelFuncionarioPermissao getFuncionarioPermissao() {
        return new ModelFuncionarioPermissao();
    }
    
    private PersistenciaFuncionarioPermissao getPersistenciaFuncionarioPermissao() {
        return persistenciaFuncionarioPermissao;
    }

    public PersistenciaFuncionario getPersistenciaFuncionario() {
        return persistenciaFuncionario;
    }
}
