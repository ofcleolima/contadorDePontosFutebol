import java.util.Scanner;

public class contadorMelhorado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] times = new String[100];
        int[] vitorias = new int[100];
        int[] empates = new int[100];
        int[] derrotas = new int[100];
        int[] pontos = new int[100];
        int totalTimes = 0;

        while (true) {
            System.out.println("\n=== CONTADOR DE FUTEBOL ===");
            System.out.println("1 - Adicionar Time");
            System.out.println("2 - Ver todos os Times");
            System.out.println("3 - Calcular Pontos de um Time");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            if (opcao == 1) {
                // Cadastrar time
                if (totalTimes < 100) {
                    System.out.print("Nome do Time: ");
                    times[totalTimes] = scanner.nextLine();

                    System.out.print("Número de Vitórias: ");
                    vitorias[totalTimes] = scanner.nextInt();

                    System.out.print("Número de Empates: ");
                    empates[totalTimes] = scanner.nextInt();

                    System.out.print("Número de Derrotas: ");
                    derrotas[totalTimes] = scanner.nextInt();
                    scanner.nextLine(); // Limpar buffer

                    // Calcular pontos automaticamente
                    pontos[totalTimes] = (vitorias[totalTimes] * 3) + (empates[totalTimes] * 1);

                    totalTimes++;
                    System.out.println("Time cadastrado com sucesso!");
                } else {
                    System.out.println("Limite máximo de times atingido!");
                }
            } else if (opcao == 2) {
                // Listar times
                System.out.println("\n--- TIMES CADASTRADOS ---");
                if (totalTimes == 0) {
                    System.out.println("Nenhum time cadastrado.");
                } else {
                    for (int i = 0; i < totalTimes; i++) {
                        System.out.printf("%d. %s - %dV %dE %dD - %d pontos\n",
                                i + 1, times[i], vitorias[i], empates[i],
                                derrotas[i], pontos[i]);
                    }
                }
            } else if (opcao == 3) {
                // Calcular pontos de um time específico
                if (totalTimes == 0) {
                    System.out.println("Nenhum time cadastrado.");
                    continue;
                }

                System.out.println("\n--- CALCULAR PONTOS ---");
                System.out.println("Times disponíveis:");
                for (int i = 0; i < totalTimes; i++) {
                    System.out.println((i + 1) + " - " + times[i]);
                }

                System.out.print("Escolha o número do time: ");
                int escolha = scanner.nextInt();
                scanner.nextLine(); // Limpar buffer

                if (escolha > 0 && escolha <= totalTimes) {
                    int index = escolha - 1;
                    exibirResultado(times[index], vitorias[index],
                            empates[index], derrotas[index], pontos[index]);
                } else {
                    System.out.println("Time inválido!");
                }
            } else if (opcao == 4) {
                // Sair
                System.out.println("Saindo do sistema...");
                break;
            } else {
                System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }

    private static void exibirResultado(String time, int vitoria, int empate, int derrota, int ponto) {
        System.out.println("\n--- RESULTADO ---");
        System.out.println("Time: " + time);
        System.out.println("Vitórias: " + vitoria + " (" + (vitoria * 3) + " pontos)");
        System.out.println("Empates: " + empate + " (" + (empate * 1) + " pontos)");
        System.out.println("Derrotas: " + derrota + " (0 pontos)");
        System.out.println("Total de pontos: " + ponto);

        int totalJogos = vitoria + empate + derrota;
        if (totalJogos > 0) {
            double aproveitamento = (ponto * 100.0) / (totalJogos * 3.0);
            System.out.printf("Aproveitamento: %.1f%%\n", aproveitamento);
        }
    }
}