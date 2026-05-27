/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.projeto_4.ctr;

import java.sql.ResultSet;
import br.com.projeto_4.dto.ClubeDTO;
import br.com.projeto_4.dao.ClubeDAO;
import br.com.projeto_4.dao.ConexaoDAO;

public class ClubeCTR {

    ClubeDAO clubeDAO = new ClubeDAO();

    public ClubeCTR() {
    }

    public String inserirClube(ClubeDTO clubeDTO) {
        try {
            if (clubeDAO.inserirClube(clubeDTO)) {
                return "Clube Cadastrado com Sucesso!!!";
            }
            return "Clube NÃO Cadastrado!!!";

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return "Clube NÃO Cadastrado";
        }
    }

    public String alterarClube(ClubeDTO clubeDTO) {
        try {
            if (clubeDAO.alterarClube(clubeDTO)) {
                return "Clube Alterado com Sucesso!!!";
            }
            return "Clube NÃO Alterado!!!";

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return "Clube NÃO Alterado!!!";
        }
    }

    public String excluirClube(ClubeDTO clubeDTO) {
        try {
            if (clubeDAO.excluirClube(clubeDTO)) {
                return "Clube Excluído com Sucesso !!! ";
            }
            return "Clube NÃO Excluído !!! ";

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return "Clube NÃO Excluído !!! ";
        }
    }

    public ResultSet consultarClube(ClubeDTO clubeDTO, int opcao) {

        ResultSet rs = null;
        rs = clubeDAO.consultarClube(clubeDTO, opcao);
        return rs;
    }

    public void CloseDB() {
        ConexaoDAO.CloseDB();
    }

}
