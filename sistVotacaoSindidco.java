import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaVotacaoPA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numCandidatos[] = new int[3];
        String nomeCandidatos[] = new String[3];
        int numVotosCandidatos[] = new int[3];
        float porcentVotosCandidatos[] = new float[3];

        boolean continuar = true;

        while(continuar){
            System.out.println("\n       ---SVPA---       ");
            System.out.println("   Sitema de Votação ");
            System.out.println("     Do Prédio Azul");
            System.out.println("+----------------------+");

            System.out.println("01 - Cadastrar Candidatos");
            System.out.println("02 - Realizar Votação");
            System.out.println("03 - Conferir Resultados");
            System.out.println("04 - Encerrar Programa");
            System.out.println("+----------------------+");

            System.out.println("Informe uma opção:");
            int numOpcao = scanner.nextInt();
            scanner.nextLine();

            switch (numOpcao){
                case 1:{
                    for (int i = 0; i < numCandidatos.length; i++) {
                        System.out.println("Informe o nome do "+(i+1)+"° candidato: ");
                        nomeCandidatos[i] = scanner.nextLine();

                        System.out.println("Informe o número do candidato: ");

                        numCandidatos[i] = scanner.nextInt();
                        scanner.nextLine();
                    }
                    System.out.println("+------------------------------------+");
                    for (int i = 0; i < 3; i++) {

                        System.out.println("CANDIDATO " + (i + 1) + "°");
                        System.out.println("Nome candidato: " + nomeCandidatos[i]);
                        System.out.println("Numero candidato: " + numCandidatos[i]);
                        System.out.println("+------------------------------------+");
                    }
                    break;
                }
                case 2:{
                    System.out.println("Responsável pela votação");
                    System.out.println("Informe o número de eleitores : ");
                    int numEleitores = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("O número limite de votos está programado para "+numEleitores+" votos.");
                    System.out.println("Votação iniciada!");

                    for (int i = 0; i < numEleitores; i++) {

                        boolean votoValido = true;

                        while (votoValido) {
                            System.out.printf("\nEleitor "+(i+1)+", informe o número do seu candidato: ");
                            try {
                                int voto = scanner.nextInt();

                                boolean candidatoEncontrado = false;

                                for (int j = 0; j < numCandidatos.length; j++) {
                                    if (voto == numCandidatos[j]) {
                                        numVotosCandidatos[j]++;
                                        candidatoEncontrado = true;
                                        System.out.println("Voto registrado com sucesso!");
                                        votoValido = false;
                                        break;
                                    }
                                }
                                if (candidatoEncontrado == false) {
                                    System.out.println("Número de candidato inválido. Tente novamente.");
                                }
                            }catch (InputMismatchException e) {
                                System.out.println("Entrada inválida. Por favor, digite apenas números.");
                                scanner.nextLine();
                            }
                        }

                    }

                    break;
                }
                case 3:{
                    if (nomeCandidatos[0] == null) {
                        System.out.println("Nenhum candidato foi cadastrado ainda. Por favor, cadastre os candidatos na opção 1.");
                        break;
                    }

                    System.out.println("\n--- Resultado da Votação ---\n");

                    int totalVotos = 0;
                    for (int i = 0; i < numVotosCandidatos.length; i++) {
                        totalVotos += numVotosCandidatos[i];
                    }

                    if (totalVotos == 0) {
                        System.out.println("Nenhum voto foi registrado ainda.");
                        break;
                    }

                    System.out.println("Total de votos registrados: " + totalVotos + "\n");

                    for (int i = 0; i < numVotosCandidatos.length; i++) {
                        float porcent = ((float) numVotosCandidatos[i] / totalVotos) * 100;
                        porcentVotosCandidatos[i] = porcent;
                    }

                    if (numVotosCandidatos[0] >= numVotosCandidatos[1] && numVotosCandidatos[0] >= numVotosCandidatos[2]) {

                        System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                nomeCandidatos[0], numVotosCandidatos[0], porcentVotosCandidatos[0]);
                        if (numVotosCandidatos[1] >= numVotosCandidatos[2]) {
                            System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                    nomeCandidatos[1], numVotosCandidatos[1], porcentVotosCandidatos[1]);
                            System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                    nomeCandidatos[2], numVotosCandidatos[2], porcentVotosCandidatos[2]);
                        } else {
                            System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                    nomeCandidatos[2], numVotosCandidatos[2], porcentVotosCandidatos[2]);
                            System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                    nomeCandidatos[1], numVotosCandidatos[1], porcentVotosCandidatos[1]);
                        }
                    } else if (numVotosCandidatos[1] >= numVotosCandidatos[0] && numVotosCandidatos[1] >= numVotosCandidatos[2]) {

                        System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                nomeCandidatos[1], numVotosCandidatos[1], porcentVotosCandidatos[1]);
                        if (numVotosCandidatos[0] >= numVotosCandidatos[2]) {
                            System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                    nomeCandidatos[0], numVotosCandidatos[0], porcentVotosCandidatos[0]);
                            System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                    nomeCandidatos[2], numVotosCandidatos[2], porcentVotosCandidatos[2]);
                        } else {
                            System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                    nomeCandidatos[2], numVotosCandidatos[2], porcentVotosCandidatos[2]);
                            System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                    nomeCandidatos[0], numVotosCandidatos[0], porcentVotosCandidatos[0]);
                        }
                    } else {

                        System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                nomeCandidatos[2], numVotosCandidatos[2], porcentVotosCandidatos[2]);
                        if (numVotosCandidatos[0] >= numVotosCandidatos[1]) {
                            System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                    nomeCandidatos[0], numVotosCandidatos[0], porcentVotosCandidatos[0]);
                            System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                    nomeCandidatos[1], numVotosCandidatos[1], porcentVotosCandidatos[1]);
                        } else {
                            System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                    nomeCandidatos[1], numVotosCandidatos[1], porcentVotosCandidatos[1]);
                            System.out.printf("Candidato: %s | Votos: %d | Porcentagem: %.2f%%\n",
                                    nomeCandidatos[0], numVotosCandidatos[0], porcentVotosCandidatos[0]);
                        }
                    }

                    break;
                }
                case 4:{
                    System.out.println("Encerrando programa.");
                    continuar = false;
                    break;
                }
                default:{
                    System.out.println("Opção inválida. Por favor, escolha uma das opções do menu.");
                }
            }
        }
    }
}
