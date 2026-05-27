package br.com.projeto_4.ctr;

import java.io.InputStream;
import java.sql.Connection;
import java.util.Map;

import javax.swing.JFrame;

import br.com.projeto_4.dao.ConexaoDAO;
import java.awt.HeadlessException;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.swing.JRViewer;

public class RelatorioCTR {

    public JFrame abrirRelatorio(String relatorio, String titulo, Map parametros){
        try {
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream("br/com/projeto_4/rels/" + relatorio);

            JasperPrint print = JasperFillManager.fillReport(inputStream, parametros, getConnection());

            CloseDB();

            JRViewer viewer = new JRViewer(print); // Cria um visualizador de relatórios JasperReports
            JFrame frame = new JFrame(titulo); // Cria um novo JFrame com o título fornecido
            frame.add(viewer); // Adiciona o visualizador ao JFrame
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // Maximiza a janela
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Fecha a janela ao clicar no botão de fechar

            return frame;

        } catch (HeadlessException | JRException e) {
            System.out.println("Problema ao abrir o relatorio! " + e.getMessage());
            return null;
        }
    }

    public Connection getConnection(){
        return ConexaoDAO.connectionDBRels();
    }

    public void CloseDB() {
        ConexaoDAO.CloseDB();
    }
}
