package aluguer;

import pds.tempo.HorarioSemanal;

public class Estacao {
    private String id;
    private String nome;
    private HorarioSemanal horario;
    private String extensao;
    private String preco_extensao;
    private String central;

    public Estacao(String id, String nome, HorarioSemanal horario, String extensao, String preco_extensao, String central) {
        this.id = id;
        this.nome = nome;
        this.horario = horario;
        this.extensao = extensao;
        this.preco_extensao = preco_extensao;
        this.central = central;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public HorarioSemanal getHorario() {
        return horario;
    }
}
