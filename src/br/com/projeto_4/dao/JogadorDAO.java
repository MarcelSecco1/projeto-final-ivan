/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.projeto_4.dao;

import java.sql.*;
import br.com.projeto_4.dto.JogadorDTO;
import br.com.projeto_4.dto.ClubeDTO;

public class JogadorDAO {

    public JogadorDAO() {
    }

    private ResultSet rs = null;
    private Statement stmt = null;

    public boolean inserirJogador(JogadorDTO jogadorDTO, ClubeDTO clubeDTO) {
        try {
            ConexaoDAO.ConectDB();
            stmt = ConexaoDAO.con.createStatement();

            String comando = "insert into jogador (nome_jog, desc_jog, cod_jog, "
                    + "num_camisa_jog, id_clu) values ( "
                    + "'" + jogadorDTO.getNome_jog() + "', "
                    + "'" + jogadorDTO.getDesc_jog() + "', "
                    + "'" + jogadorDTO.getCod_jog() + "', "
                    + jogadorDTO.getNum_camisa_jog()+ ", "
                    + clubeDTO.getId_clu() + ") ";

            stmt.execute(comando.toUpperCase());
            ConexaoDAO.con.commit();
            stmt.close();
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        } finally {
            ConexaoDAO.CloseDB();
        }
    }

    public boolean alterarJogador(JogadorDTO jogadorDTO, ClubeDTO clubeDTO) {
        try {
            ConexaoDAO.ConectDB();
            stmt = ConexaoDAO.con.createStatement();

            String comando = "update jogador set "
                    + "nome_jog = '" + jogadorDTO.getNome_jog() + "', "
                    + "desc_jog = '" + jogadorDTO.getDesc_jog() + "', "
                    + "cod_jog = '" + jogadorDTO.getCod_jog() + "', "
                    + "num_camisa_jog = '" + jogadorDTO.getNum_camisa_jog() + "', "
                    + "id_clu = " + clubeDTO.getId_clu() + " "
                    + "where id_jog = " + jogadorDTO.getId_jog();

            stmt.execute(comando.toUpperCase());

            ConexaoDAO.con.commit();

            stmt.close();

            return true;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        } finally {

            ConexaoDAO.CloseDB();
        }
    }

    public boolean excluirJogador(JogadorDTO jogadorDTO) {
        try {
            ConexaoDAO.ConectDB();

            stmt = ConexaoDAO.con.createStatement();

            String comando = "delete from jogador where id_jog = "
                    + jogadorDTO.getId_jog();

            stmt.execute(comando);

            ConexaoDAO.con.commit();

            stmt.close();

            return true;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        } finally {
            ConexaoDAO.CloseDB();
        }
    }

    public ResultSet consultarJogador(JogadorDTO jogadorDTO, int opcao) {
        try {
            ConexaoDAO.ConectDB();

            stmt = ConexaoDAO.con.createStatement();

            String comando = "";

            switch (opcao) {
                case 1:
                    comando = "select j.* "
                            + "from jogador j "
                            + "where j.nome_jog ilike '" + jogadorDTO.getNome_jog() + "%' "
                            + "order by j.nome_jog";
                    break;
                case 2:
                    comando = "Select j. *, c.nome_clu, c.id_clu "
                            + "from jogador j, clube c "
                            + "where j.id_clu = c.id_clu and "
                            + "j.id_jog = " + jogadorDTO.getId_jog();
                    break;
            }

            rs = stmt.executeQuery(comando.toUpperCase());
            return rs;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return rs;
        }
    }
}
