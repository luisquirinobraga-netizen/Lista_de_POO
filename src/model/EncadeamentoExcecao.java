package model;

public class EncadeamentoExcecao {
    public static int lerNumero(String texto) throws ProcessamentoDadoException {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            throw new ProcessamentoDadoException("Falha ao converter o valor '" + texto + "' para inteiro.", ex);
        }
    }

    public static void main(String[] args) {
        try {
            lerNumero("abc");
        } catch (ProcessamentoDadoException e) {
            System.out.println("Mensagem da excecao lancada: " + e.getMessage());
            System.out.println("Causa original (getCause): " + e.getCause());
            System.out.println("Mensagem da causa original: " + e.getCause().getMessage());
        }
    }
}

class ProcessamentoDadoException extends Exception {
    public ProcessamentoDadoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}