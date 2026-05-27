/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.projeto_4.dao;

import java.sql.*;
import br.com.projeto_4.dto.ClubeDTO;
import java.text.SimpleDateFormat;

public class ClubeDAO {

    public ClubeDAO() {
    }

    SimpleDateFormat data_format = new SimpleDateFormat("dd/mm/yyyy");
    private ResultSet rs = null;
    private Statement stmt = null;

    public boolean inserirClube(ClubeDTO clubeDTO) {
        try {
            ConexaoDAO.ConectDB();
            stmt = ConexaoDAO.con.createStatement();

            String comando = "insert into clube (nome_clu, cnpj_clu, tel_clu, "
                    + "data_cad_clu) values ( "
                    + "'" + clubeDTO.getNome_clu() + "', "
                    + "'" + clubeDTO.getCnpj_clu() + "', "
                    + "'" + clubeDTO.getTel_clu() + "', "
                    + "to_date('" + data_format.format(clubeDTO.getData_cad_clu()) + "','dd/mm/yyyy')) ";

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

    public boolean alterarClube(ClubeDTO clubeDTO) {
        try {
            ConexaoDAO.ConectDB();
            stmt = ConexaoDAO.con.createStatement();

            String comando = "update clube set "
                    + "nome_clu = '" + clubeDTO.getNome_clu() + "', "
                    + "cnpj_clu = '" + clubeDTO.getCnpj_clu() + "', "
                    + "tel_clu = '" + clubeDTO.getTel_clu() + "', "
                    + "data_cad_clu = to_date('" + data_format.format(clubeDTO.getData_cad_clu()) + "','dd/mm/yyyy') "
                    + "where id_clu = " + clubeDTO.getId_clu();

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

    public boolean excluirClube(ClubeDTO clubeDTO) {
        try {
            ConexaoDAO.ConectDB();

            stmt = ConexaoDAO.con.createStatement();

            String comando = "delete from clube where id_clu = "
                    + clubeDTO.getId_clu();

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

    public ResultSet consultarClube(ClubeDTO clubeDTO, int opcao) {
        try {
            ConexaoDAO.ConectDB();

            stmt = ConexaoDAO.con.createStatement();

            String comando = "";

            switch (opcao) {
                case 1:
                    comando = "select c.* "
                            + "from clube c "
                            + "where c.nome_clu ilike '" + clubeDTO.getNome_clu() + "%' "
                            + "order by c.nome_clu";
                    break;
                case 2:
                    comando = " select c.nome_clu, c.cnpj_clu, c.tel_clu, "
                            + " to_char(c.data_cad_clu, 'dd/mm/YYYY') as data_cad_clu "
                            + " from clube c "
                            + " where c.id_clu = " + clubeDTO.getId_clu();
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
