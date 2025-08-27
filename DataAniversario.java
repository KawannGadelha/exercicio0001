package br.educacao.unipe.aps2.exercicio1;

public class DataAniversario {
    private int dia;
    private int mes;

    public DataAniversario(int dia, int mes) {
        this.dia = dia;
        this.mes = mes;
    }

    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    @Override
    public boolean equals(Object outraData) {
        if (outraData instanceof DataAniversario) {
            DataAniversario outra = (DataAniversario) outraData;
            return this.dia == outra.dia && this.mes == outra.mes;
        }
        return false;
    }

    @Override
    public String toString() {
        return dia + "/" + mes;
    }
}
