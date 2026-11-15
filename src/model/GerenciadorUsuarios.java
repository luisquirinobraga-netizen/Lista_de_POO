package model;

import java.util.HashMap;
import java.util.Map;

public class GerenciadorUsuarios {
    private Map<String, Usuario> usuarios;

    public GerenciadorUsuarios() {
        this.usuarios = new HashMap<>();
    }

    public boolean inserirUsuario(Usuario usuario) {
        if (usuario == null || usuario.getEmail() == null) {
            return false;
        }

        String emailNormalizado = usuario.getEmail().trim().toLowerCase();

        if (usuarios.containsKey(emailNormalizado)) {
            System.out.println("Erro: Já existe um usuário cadastrado com o e-mail " + usuario.getEmail());
            return false;
        }

        usuarios.put(emailNormalizado, usuario);
        System.out.println("Usuário " + usuario.getNome() + " cadastrado com sucesso!");
        return true;
    }

    public void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        System.out.println("\n--- Lista de Usuários ---");
        for (Usuario u : usuarios.values()) {
            System.out.println(u);
        }
        System.out.println("-------------------------\n");
    }

    public boolean removerUsuario(String email) {
        if (email == null) return false;

        String emailNormalizado = email.trim().toLowerCase();

        if (usuarios.remove(emailNormalizado) != null) {
            System.out.println("Usuário com e-mail " + email + " removido com sucesso!");
            return true;
        } else {
            System.out.println("Erro: Usuário com e-mail " + email + " não encontrado.");
            return false;
        }
    }
}
