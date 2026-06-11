import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GeradorSenha {

    // Constantes que serão usadas para as senhas
    private static final String MAIUSCULAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String MINUSCULAS = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMEROS = "0123456789";
    private static final String ESPECIAIS = "!@#$%^&*()-_=+[]{}|;:,.<>?";

    /*
     * Mét0do responsável por gerar uma senha aleatória segura.
     * @param comprimento Quantidade de caracteres que a senha terá.
     * @return A senha gerada em formato de texto (String).
     */

    public String gerarSenha(int comprimento) {
        SecureRandom random = new SecureRandom();

        // Usaremos uma lista de caracteres para conseguir embaralhar no final
        List<Character> caracteresSenha = new ArrayList<>();

        // --- PASSO 1: Garantir pelo menos um de cada tipo obrigatório ---
        caracteresSenha.add(MAIUSCULAS.charAt(random.nextInt(MAIUSCULAS.length())));
        caracteresSenha.add(MINUSCULAS.charAt(random.nextInt(MINUSCULAS.length())));
        caracteresSenha.add(NUMEROS.charAt(random.nextInt(NUMEROS.length())));
        caracteresSenha.add(ESPECIAIS.charAt(random.nextInt(ESPECIAIS.length())));

        // --- PASSO 2: Preencher o restante da senha aleatoriamente ---
        String poolCompleto = MAIUSCULAS + MINUSCULAS + NUMEROS + ESPECIAIS;

        // Como já adicionamos 4 caracteres fixos, o loop roda até atingir o comprimento total pedido
        for (int i = 4; i < comprimento; i++) {
            caracteresSenha.add(poolCompleto.charAt(random.nextInt(poolCompleto.length())));
        }

        // --- PASSO 3: Embaralhar a lista (O Pulo do Gato) ---
        // Se não embaralhar, toda senha começaria com: Maiúscula, Minúscula, Número, Especial
        Collections.shuffle(caracteresSenha, random);

        // Converte a lista de caracteres de volta para uma String única
        StringBuilder senhaFinal = new StringBuilder();
        for (char c : caracteresSenha) {
            senhaFinal.append(c);
        }
        return senhaFinal.toString();
    }
}