import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Instanciamos as nossas duas classes de serviço
        GeradorSenha geradorSenha = new GeradorSenha();
        ValidadorSenha validadorSenha = new ValidadorSenha();

        int opcao;

        do {
            // Exibição do Menu Principal
            System.out.println("\n====================================================");
            System.out.println("       🛡️  SISTEMA DE SEGURANÇA DE SENHAS  🛡️");
            System.out.println("====================================================");
            System.out.println("[ 1 ] Gerar Senha Aleatória Forte");
            System.out.println("[ 2 ] Validar Força de uma Senha");
            System.out.println("[ 3 ] Sair do Programa");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer do teclado (evita bugs ao ler texto depois)

            switch (opcao) {
                case 1:
                    // --- FLUXO DO GERADOR DE SENHAS ---
                    System.out.println("\n--- 🔐 GERADOR DE SENHAS ---");
                    System.out.print("Digite o comprimento da senha aleatória (mínimo 4): ");
                    int comprimento = scanner.nextInt();

                    // Validação que você construiu no passo anterior!
                    while (comprimento < 4) {
                        System.out.println("❌ ERRO: Para sua segurança, a senha deve ter 4 caracteres ou mais!");
                        System.out.print("Digite o comprimento novamente: ");
                        comprimento = scanner.nextInt();
                    }

                    String senhaGerada = geradorSenha.gerarSenha(comprimento);
                    System.out.println("\n======================================");
                    System.out.println("✨ Senha gerada com sucesso!");
                    System.out.println("👉 " + senhaGerada);
                    System.out.println("======================================");
                    break;

                case 2:
                    // --- FLUXO DO VALIDADOR DE SENHAS ---
                    System.out.println("\n--- 🔍 VALIDADOR DE SENHAS ---");
                    System.out.print("Digite a senha que deseja analisar: ");
                    String senhaParaValidar = scanner.nextLine();

                    // Chamamos o validador que analisa a força da senha
                    String resultadoAnalise = validadorSenha.verificarForca(senhaParaValidar);

                    System.out.println("\n======================================");
                    System.out.println("📊 RESULTADO DA ANÁLISE:");
                    System.out.println(resultadoAnalise);
                    System.out.println("======================================");
                    break;

                case 3:
                    System.out.println("\n🔒 Sistema encerrado com segurança. Até logo!");
                    break;

                default:
                    System.out.println("⚠️ Opção inválida! Escolha um número entre 1 e 3.");
                    break;
            }

        } while (opcao != 3); // O programa continua rodando até que o usuário digite 3

        scanner.close();
    }
}