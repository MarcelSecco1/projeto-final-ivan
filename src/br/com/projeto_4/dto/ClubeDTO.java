/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.projeto_4.dto;
import java.util.Date;

/**
 *
 * @author Marcel
 */
public class ClubeDTO {
    private String nome_clu, cnpj_clu, tel_clu;
    private Date data_cad_clu;
    private int id_clu;

    public String getNome_clu() {
        return nome_clu;
    }

    public void setNome_clu(String nome_clu) {
        this.nome_clu = nome_clu;
    }

    public String getCnpj_clu() {
        return cnpj_clu;
    }

    public void setCnpj_clu(String cnpj_clu) {
        this.cnpj_clu = cnpj_clu;
    }

    public String getTel_clu() {
        return tel_clu;
    }

    public void setTel_clu(String tel_clu) {
        this.tel_clu = tel_clu;
    }

    public Date getData_cad_clu() {
        return data_cad_clu;
    }

    public void setData_cad_clu(Date data_cad_clu) {
        this.data_cad_clu = data_cad_clu;
    }

    public int getId_clu() {
        return id_clu;
    }

    public void setId_clu(int id_clu) {
        this.id_clu = id_clu;
    }

   
    
    
}
