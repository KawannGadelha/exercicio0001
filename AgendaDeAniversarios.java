package br.educacao.unipe.aps2.exercicio1;

import java.util.List;

public interface AgendaDeAniversarios {
    void adicionarAniversariante(String nome, int dia, int mes);

    List<String> obterAniversariantesDoDia(int dia, int mes);

    void removerAniversariante(String nomeAniversariante);
}
