package Exercicio_Resolvido_01;
import java.util.Scanner;
public class Main {


        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Nome do trabalhador: ");
            String nome = sc.nextLine();

            System.out.print("Nivel (JUNIOR, MID_LEVEL ou SENIOR): ");
            WorkerLevel nivel = WorkerLevel.valueOf(sc.nextLine());

            System.out.print("Salario base: ");
            double salarioBase = sc.nextDouble();

            Worker trabalhador = new Worker(nome, nivel, salarioBase);

            System.out.print("Quantos contratos? ");
            int n = sc.nextInt();

            for (int i = 1; i <= n; i++) {

                System.out.println("\nContrato #" + i);

                System.out.print("Data (dd/MM/yyyy): ");
                String data = sc.next();

                System.out.print("Valor por hora: ");
                double valorHora = sc.nextDouble();

                System.out.print("Horas trabalhadas: ");
                int horas = sc.nextInt();

                trabalhador.adicionarContrato(data, valorHora, horas);
            }

            System.out.print("\nDigite mes e ano (MM/yyyy): ");
            String dataBusca = sc.next();

            int mes = Integer.parseInt(dataBusca.substring(0, 2));
            int ano = Integer.parseInt(dataBusca.substring(3, 7));

            double salario = trabalhador.calcularSalario(mes, ano);

            System.out.println("\nNome: " + trabalhador.getNome());
            System.out.printf("Salario no periodo: R$ %.2f%n", salario);

            sc.close();
        }
    }

