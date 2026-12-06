package model;

public class Pessoa {
    private int idade;

    public Pessoa(int idade) {
        this.idade = idade;
    }

    public void definirIdade(int idade) throws IdadeInvalidaException {
        if (idade < 0 || idade > 150) {
            throw new IdadeInvalidaException("Idade invalida: " + idade + ". Deve estar entre 0 e 150.");
        }
        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }
}