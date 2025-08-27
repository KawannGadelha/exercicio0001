package br.educacao.unipe.aps2.exercicio1;

import java.util.ArrayList;
import java.util.List;

public class MinhaAgendaDeAniversarios implements AgendaDeAniversarios {
    private List<Aniversariante> lista = new ArrayList<>();

    @Override
    public void adicionarAniversariante(String nome, int dia, int mes) {
        lista.add(new Aniversariante(nome, dia, mes));
    }

    @Override
    public List<String> obterAniversariantesDoDia(int dia, int mes) {
        List<String> nomes = new ArrayList<>();
        DataAniversario data = new DataAniversario(dia, mes);

        for (Aniversariante a : lista) {
            if (a.getDataAniversario().equals(data)) {
                nomes.add(a.getNome());
            }
        }
        return nomes;
    }

    @Override
    public void removerAniversariante(String nomeAniversariante) {
        lista.removeIf(a -> a.getNome().equalsIgnoreCase(nomeAniversariante));
    }

    @Override
    public String toString() {
        return lista.toString();
    }
}
