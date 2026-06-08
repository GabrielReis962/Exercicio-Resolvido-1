package Exercicio_Resolvido_01;
import java.util.ArrayList;


    public class Worker {

        private String nome;
        private WorkerLevel nivel;
        private double salarioBase;
        private ArrayList<String> datas = new ArrayList<>();
        private ArrayList<Double> valores = new ArrayList<>();

        public Worker(String nome, WorkerLevel nivel, double salarioBase) {
            this.nome = nome;
            this.nivel = nivel;
            this.salarioBase = salarioBase;
        }

        public void adicionarContrato(String data, double valorHora, int horas) {
            datas.add(data);
            valores.add(valorHora * horas);
        }

        public double calcularSalario(int mes, int ano) {
            double total = salarioBase;

            for (int i = 0; i < datas.size(); i++) {
                String data = datas.get(i);

                int mesContrato = Integer.parseInt(data.substring(3, 5));
                int anoContrato = Integer.parseInt(data.substring(6, 10));

                if (mesContrato == mes && anoContrato == ano) {
                    total += valores.get(i);
                }
            }

            return total;
        }

        public String getNome() {
            return nome;
        }
    }

