/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.projeto_4.ctr;

import java.sql.ResultSet;
import br.com.projeto_4.dto.ClubeDTO;
import br.com.projeto_4.dto.JogadorDTO;
import br.com.projeto_4.dao.JogadorDAO;
import br.com.projeto_4.dao.ConexaoDAO;

public class JogadorCTR {

    JogadorDAO jogadorDAO = new JogadorDAO();

    public JogadorCTR() {
    }

    public String inserirJogador(JogadorDTO jogadorDTO, ClubeDTO clubeDTO) {
        try {
            if (jogadorDAO.inserirJogador(jogadorDTO, clubeDTO)) {
                return "Jogador Cadastrado com Sucesso!!!";
            }
            return "Jogador NÃO Cadastrado!!!";

        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return "Jogador NÃO Cadastrado";
        }
    }

    public String alterarJogador(JogadorDTO jogadorDTO, ClubeDTO clubeDTO) {
        try {
            if (jogadorDAO.alterarJogador(jogadorDTO, clubeDTO)) {
                return "Jogador Alterado com Sucesso!!!";
            }
            return "Jogador NÃO Alterado!!!";

        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return "Jogador NÃO Alterado!!!";
        }
    }
    public String excluirJogador(JogadorDTO jogadorDTO) {

        try {
            if (jogadorDAO.excluirJogador(jogadorDTO)) {
                return "Jogador Excluído com Sucesso !!! ";
            }
            return "Jogador NÃO Excluído !!! ";

        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return " Jogador NÃO Excluído !!! ";
        }
    }
    public ResultSet consultarJogador(JogadorDTO produtoDTO, int opcao) {
        ResultSet rs = null;
        rs = jogadorDAO.consultarJogador(produtoDTO, opcao);
        return rs;
    }

    public void CloseDB() {
        ConexaoDAO.CloseDB();
    }

}
