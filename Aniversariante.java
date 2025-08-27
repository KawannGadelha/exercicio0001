package br.educacao.unipe.aps2.exercicio1;

public class Aniversariante {
    private String nome;
    private DataAniversario dataAniversario;

    // Construtor 1: recebe nome, dia e mês
    public Aniversariante(String nome, int dia, int mes) {
        this.nome = nome;
        this.dataAniversario = new DataAniversario(dia, mes);
    }

    // Construtor 2: recebe nome e objeto DataAniversario
    public Aniversariante(String nome, DataAniversario data) {
        this.nome = nome;
        this.dataAniversario = data;
    }

    public String getNome() {
        return nome;
    }

    public DataAniversario getDataAniversario() {
        return dataAniversario;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Aniversariante) {
            Aniversariante outro = (Aniversariante) obj;
            return this.nome.equalsIgnoreCase(outro.nome) &&
                   this.dataAniversario.equals(outro.dataAniversario);
        }
        return false;
    }

    @Override
    public String toString() {
        return nome + " - " + dataAniversario.toString();
    }
}
