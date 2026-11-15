import model.*;

void main() {
    //4.
    GerenciadorUsuarios sistema = new GerenciadorUsuarios();
    sistema.inserirUsuario(new Usuario("ana@email.com", "Ana Silva", "senha123"));
    sistema.inserirUsuario(new Usuario("carlos@email.com", "Carlos Souza", "abc456"));
    sistema.inserirUsuario(new Usuario("ana@email.com", "Ana Clone", "outrasenha"));
    sistema.listarUsuarios();
    sistema.removerUsuario("carlos@email.com");
    sistema.removerUsuario("inexistente@email.com");
    sistema.listarUsuarios();
    //5.
    SimuladorNavegador navegador = new SimuladorNavegador();
    navegador.visitarPagina("Home - Google");
    navegador.visitarPagina("Busca: Livros de Java");
    navegador.visitarPagina("Detalhes do Livro - Clean Code");
    navegador.exibirHistoricoCompleto();
    System.out.println("--- Clicando em 'Voltar' ---");
    navegador.voltarPagina();
    System.out.println("\n--- Clicando em 'Voltar' novamente ---");
    navegador.voltarPagina();
    navegador.exibirHistoricoCompleto();
}
