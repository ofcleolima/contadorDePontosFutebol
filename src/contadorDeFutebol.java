import java.util.Scanner;

public class contadorDeFutebol {
    public static void main(String[] args){
        //adicionar times
        //vitorias 3 pontos
        //Empates 1 ponto
        //Percas 0 pontos
        //mostrar resultado com o nome do time

        Scanner scanner = new Scanner(System.in);

        //time e quantidades de pontos
        System.out.println("Olá digite seu Time: ");
        String Time = scanner.nextLine();

        System.out.println("Quantas Vitórias?: ");
        String vitoriasStr = scanner.nextLine();
        int Vitorias = Integer.parseInt(vitoriasStr);

        System.out.println("Quantos Empates?: ");
        String empatesStr = scanner.nextLine();
        int Empates = Integer.parseInt(empatesStr);

        System.out.println("Quantas Derrotas?: ");
        String derrotasStr = scanner.nextLine();
        int Derrotas = Integer.parseInt(derrotasStr);

        //calculo dos pontos
        int pontosVitorias = Vitorias * 3;
        int pontosEmpates = Empates * 1;
        int pontosDerrotas = 0;
        int total = pontosVitorias + pontosEmpates + pontosDerrotas;

        //imprimindo resultados
        System.out.println("\n--- RESULTADO ---");
        System.out.println("Time: " + Time);
        System.out.println("Vitórias: " + Vitorias + " (" + pontosVitorias + " pontos)");
        System.out.println("Empates: " + Empates + " (" + pontosEmpates + " pontos)");
        System.out.println("Derrotas: " + Derrotas + " (" + pontosDerrotas + " pontos)");
        System.out.println("Total de pontos: " + total);

        scanner.close();
    }
}
