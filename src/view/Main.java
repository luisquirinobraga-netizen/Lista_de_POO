import model.*;

void main() {
    Pessoa pessoa = new Pessoa(20);

    try {
        pessoa.definirIdade(25);
        System.out.println("Idade cadastrada: " + pessoa.getIdade());
        pessoa.definirIdade(200);
    } catch (IdadeInvalidaException ex) {
        System.out.println("Erro: " + ex.getMessage());
    }
}