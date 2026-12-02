import java.sql.Date;
import java.util.Scanner;

/**
 * Funções auxiliares para ler dados do teclado.
 * Usamos um único Scanner para o programa todo e sempre lemos a linha
 * inteira (nextLine), assim é possível digitar textos com espaço (ex: "Ala Norte").
 */
public class Entrada {
    private static Scanner input = new Scanner(System.in);

    public static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return input.nextLine().trim();
    }

    // Para campos opcionais: se o usuário não digitar nada, retorna null
    public static String lerTextoOpcional(String mensagem) {
        String texto = lerTexto(mensagem);
        if (texto.isEmpty()) {
            return null;
        }
        return texto;
    }

    public static int lerInt(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite um número inteiro.");
            }
        }
    }

    public static double lerDouble(String mensagem) {
        while (true) {
            try {
                // aceita tanto 10.5 quanto 10,5
                return Double.parseDouble(lerTexto(mensagem).replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite um número (ex: 10.5).");
            }
        }
    }

    public static Date lerData(String mensagem) {
        while (true) {
            try {
                return Date.valueOf(lerTexto(mensagem));
            } catch (IllegalArgumentException e) {
                System.out.println("Data inválida! Use o formato AAAA-MM-DD (ex: 2020-05-31).");
            }
        }
    }
}
