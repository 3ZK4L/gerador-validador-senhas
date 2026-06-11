public class ValidadorSenha {
    /**
     * Analisa uma senha e retorna o nível de segurança dela.
     * @param senha A senha digitada pelo usuário para ser avaliada.
     * @return Uma String indicando se a senha é FRACA, MÉDIA ou FORTE.
     */

    public String verificarForca(String senha) {
        int pontuacao = 0;

        if (senha.length() >= 8) {
            pontuacao += 2; // Ganha mais pontos se for longa
        }
        else if (senha.length() >= 4) {
            pontuacao += 1;
        }

        boolean temMaiuscula = false;
        boolean temMinuscula = false;
        boolean temNumero = false;
        boolean temEspecial = false;

        // Vamos analisar cada caractere da senha usando um loop
        for (int i = 0; i < 8; i++) {
            // Dentro do loop for da classe ValidadorSenha:
            char c = senha.charAt(i);

            if (Character.isUpperCase(c)) {
                temMaiuscula = true;
            }
            if (Character.isLowerCase(c)) {
                temMinuscula = true;
            }
            if (Character.isDigit(c)) {
                temNumero = true;
            }
// Se não for letra e nem número, é especial (considerando os símbolos e pontuações)
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
                temEspecial = true;
            }
        }

        // Somando a pontuação baseada nos critérios atendidos
        if (temMaiuscula) pontuacao++;
        if (temMinuscula) pontuacao++;
        if (temMaiuscula) pontuacao++;
        if (temMaiuscula) pontuacao++;

        // Classificação final baseada nos pontos acumulados

        // --- NOVA CALIBRAÇÃO DE NOTAS (Escala de 0 a 6 pontos) ---
        if (pontuacao <= 2) {
            // Senhas muito curtas e sem mistura de caracteres
            return "❌ MUITO FRACA (Esta senha é EXTREMAMENTE fraca e pode ser facilmente hackeada!)";

        } else if (pontuacao == 3 || pontuacao == 4) {
            // Senhas que têm alguma mistura, mas ainda são muito curtas ou previsíveis
            return "🔴 FRACA (Muito fácil de ser hackeada!)";

        } else if (pontuacao == 5) {
            // Senhas como a "@32aRt" (têm tudo, mas são curtas) ou senhas longas sem símbolos
            return "🟡 MÉDIA (Boa, mas pode melhorar adicionando mais símbolos ou tamanho)";

        } else {
            // Só chega aqui quem fizer 6 pontos cravados (Tamanho >= 8 E todos os 4 tipos de caracteres)
            return "🟢 FORTE (Excelente! Padrão de segurança elevado)";
        }
    }
}
