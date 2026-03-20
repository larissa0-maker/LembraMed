package model;


public class Medicamento {

    private int id;
    private String nome;
    private String dosagem;
    private String horario;

    public Medicamento() {
    }

    public Medicamento(int id, String nome, String dosagem, String horario) {
        this.id = id;
        this.nome = nome;
        this.dosagem = dosagem;
        this.horario = horario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDosagem() {
        return dosagem;
    }

    public void setDosagem(String dosagem) {
        this.dosagem = dosagem;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

}

