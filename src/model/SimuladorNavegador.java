package model;

import java.util.Stack;

public class SimuladorNavegador {
    private Stack<String> pilhaHistorico;

    public SimuladorNavegador() {
        this.pilhaHistorico = new Stack<>();
    }

    public void visitarPagina(String tituloPagina) {
        pilhaHistorico.push(tituloPagina);
        System.out.println("🌐 Navegando para: " + tituloPagina);
    }

    public void voltarPagina() {
        if (pilhaHistorico.isEmpty()) {
            System.out.println("⚠️ Histórico vazio! Não há páginas anteriores.");
            return;
        }

        String paginaSaindo = pilhaHistorico.pop();
        System.out.println("🔙 Saindo de: " + paginaSaindo);

        if (!pilhaHistorico.isEmpty()) {
            System.out.println("📄 Página atual: " + pilhaHistorico.peek());
        } else {
            System.out.println("🏁 Você fechou todas as abas / Histórico zerado.");
        }
    }

    public void exibirPaginaAtual() {
        if (pilhaHistorico.isEmpty()) {
            System.out.println("Nenhuma página aberta no momento.");
        } else {
            System.out.println("📍 Página Atual: " + pilhaHistorico.peek());
        }
    }

    public void exibirHistoricoCompleto() {
        System.out.println("\n--- Pilha de Histórico ---");
        if (pilhaHistorico.isEmpty()) {
            System.out.println("(Vazio)");
        } else {
            // Percorrendo do topo para a base para melhor visualização
            for (int i = pilhaHistorico.size() - 1; i >= 0; i--) {
                System.out.println(" -> " + pilhaHistorico.get(i));
            }
        }
        System.out.println("---------------------------\n");
    }
}