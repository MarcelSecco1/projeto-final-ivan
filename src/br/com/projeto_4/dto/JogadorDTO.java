package br.com.projeto_4.dto;


public class JogadorDTO {
    private String nome_jog, desc_jog, cod_jog;
    private int id_jog, num_camisa_jog;

    public String getNome_jog() {
        return nome_jog;
    }

    public void setNome_jog(String nome_jog) {
        this.nome_jog = nome_jog;
    }

    public String getDesc_jog() {
        return desc_jog;
    }

    public void setDesc_jog(String desc_jog) {
        this.desc_jog = desc_jog;
    }

    public String getCod_jog() {
        return cod_jog;
    }

    public void setCod_jog(String cod_jog) {
        this.cod_jog = cod_jog;
    }

    public int getNum_camisa_jog() {
        return num_camisa_jog;
    }

    public void setNum_camisa_jog(int num_camisa_jog) {
        this.num_camisa_jog = num_camisa_jog;
    }

  
    public int getId_jog() {
        return id_jog;
    }

    public void setId_jog(int id_jog) {
        this.id_jog = id_jog;
    }


}
