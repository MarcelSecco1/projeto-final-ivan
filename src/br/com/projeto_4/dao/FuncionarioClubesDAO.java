/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.projeto_4.dao;

import br.com.projeto_4.dto.FuncionarioDTO;

import java.sql.*;
import javax.swing.JTable;

/**
 *
 * @author paulo
 */
public class FuncionarioClubesDAO {

    Statement stmt = null;

    public FuncionarioClubesDAO() {
    }

    public boolean inserirFuncionarioClube(FuncionarioDTO funcionarioDTO, JTable clubes, String tipo) {
        try {
            ConexaoDAO.ConectDB();

            stmt = ConexaoDAO.con.createStatement();

            for (int cont = 0; cont < clubes.getRowCount(); cont++) {
                String comando = "insert into funcionario_clubes (id_fun, id_clu, "
                        + "tipo_entrada, data_inicio) values ("
                        + funcionarioDTO.getId_fun() + ", "
                        + clubes.getValueAt(cont, 0) + ", "
                        + "'" + tipo + "', "
                        + "CURRENT_DATE)";

                System.out.println(comando);
                stmt.execute(comando);
            }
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

}
