/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.projeto_4.ctr;

import br.com.projeto_4.dao.ConexaoDAO;
import br.com.projeto_4.dao.FuncionarioClubesDAO;
import br.com.projeto_4.dto.FuncionarioDTO;
import javax.swing.JTable;

public class FuncionarioClubesCTR {

    FuncionarioClubesDAO funcionarioClubeDAO = new FuncionarioClubesDAO();

    // Construtor
    public FuncionarioClubesCTR() {

    }

    public String inserirFuncionarioClube(FuncionarioDTO funcionarioDTO, JTable clubes, String tipo) {
        try {
            if (funcionarioClubeDAO.inserirFuncionarioClube(funcionarioDTO, clubes, tipo)) {
                return "Funcionário registrado no clube com Sucesso!!!";
            }
            return "Funcionário NÃO registrado!!";

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return "Funcionário NÃO registrado!";
        }
    }

    public void CloseDB() {
        ConexaoDAO.CloseDB();
    }

}
