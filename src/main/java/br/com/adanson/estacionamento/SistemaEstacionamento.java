package br.com.adanson.estacionamento;

import java.util.Locale;
import java.util.Scanner;


public class SistemaEstacionamento {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("SISTEMA DE ESTACIONAMENTO\n");
        System.out.println("1 - Moto");
        System.out.println("2 - Carro");
        System.out.println("3 - Caminhonete");
        System.out.println("0 - Encerrar expediente\n");

        final double TARIFA_MOTO = 3.00;
        final double TARIFA_CARRO = 5.00;
        final double TARIFA_CAMINHONETE = 8.00;

        final int MINUTOS_POR_HORA = 60;
        final int TEMPO_MINIMO_MINUTOS = 1;
        final int TEMPO_MAXIMO_MINUTOS = 1440;

        final int HORAS_DESCONTO_FAIXA_1 = 6;
        final int HORAS_DESCONTO_FAIXA_2 = 12;
        final double PERCENTUAL_DESCONTO_FAIXA_1 = 0.10;
        final double PERCENTUAL_DESCONTO_FAIXA_2 = 0.20;

        int codEstacionamento;
        int permanencia;
        String tipoVeiculo = "";
        double tarifaHora = 0.00;

        int veiculosAtendidos = 0;
        int motosAtendidos = 0;
        int carrosAtendidos = 0;
        int caminhonetesAtendidos = 0;
        double faturamentoBruto = 0.0;
        double totalDescontos = 0.0;
        double maiorValor = 0.0;

        boolean codValido;

        do {
            System.out.print("Digite o código do tipo do veículo: ");
            codValido = true;
            codEstacionamento = sc.nextInt();
            switch (codEstacionamento) {
                case 1:
                    tipoVeiculo = "Moto";
                    tarifaHora = TARIFA_MOTO;
                    break;
                case 2:
                    tipoVeiculo = "Carro";
                    tarifaHora = TARIFA_CARRO;
                    break;
                case 3:
                    tipoVeiculo = "Caminhonete";
                    tarifaHora = TARIFA_CAMINHONETE;
                    break;
                case 0:
                    codValido = false;
                    break;
                default:
                    codValido = false;
                    System.out.println("Código Inválido! Tente novamente...");
                    break;
            }

            if (codValido) {
                System.out.print("Digite o tempo de permanência em minutos: ");
                permanencia = sc.nextInt();

                while ( permanencia < TEMPO_MINIMO_MINUTOS || permanencia > TEMPO_MAXIMO_MINUTOS) {
                    System.out.print("Tempo de permanência inválido! Tente novamente: ");
                    permanencia = sc.nextInt();
                }

                veiculosAtendidos++;

                if (codEstacionamento == 1) {
                    motosAtendidos++;
                } else if (codEstacionamento == 2) {
                    carrosAtendidos++;
                } else {
                    caminhonetesAtendidos++;
                }

                System.out.printf("Tipo de veículo: %d%n", codEstacionamento);
                System.out.printf("Tempo de permanência (minutos): %d%n\n", permanencia);

                double horas = (double) permanencia / MINUTOS_POR_HORA;
                int horasCobradas = (int) Math.ceil(horas);
                double valorBruto = tarifaHora * horasCobradas;
                double desconto = 0.0;

                if (horasCobradas > HORAS_DESCONTO_FAIXA_2) {
                    desconto = valorBruto * PERCENTUAL_DESCONTO_FAIXA_2;
                } else if (horasCobradas > HORAS_DESCONTO_FAIXA_1) {
                    desconto = valorBruto * PERCENTUAL_DESCONTO_FAIXA_1;
                }

                double valorFinal = valorBruto - desconto;

                if (valorFinal > maiorValor) {
                    maiorValor = valorFinal;
                }

                System.out.println("--- COMPROVANTE ---");
                System.out.printf("Veículo: %s%n", tipoVeiculo);
                System.out.printf("Horas cobradas: %d%n", horasCobradas);
                System.out.printf("Valor bruto: R$ %.2f%n", valorBruto);
                System.out.printf("Desconto: R$ %.2f%n", desconto);
                System.out.printf("Valor final: R$ %.2f%n\n", valorFinal);

                faturamentoBruto += valorBruto;
                totalDescontos += desconto;
            }
        } while (codEstacionamento != 0);

        double caminhonetesPercentual = 0.0;
        double faturamentoLiquido = faturamentoBruto - totalDescontos;
        double valorMedio = 0.0;
        double motosPercentual = 0.0;
        double carrosPercentual = 0.0;

        if (veiculosAtendidos > 0) {
            valorMedio = faturamentoLiquido / veiculosAtendidos;
            motosPercentual = ((double) motosAtendidos / veiculosAtendidos) * 100;
            carrosPercentual = ((double) carrosAtendidos / veiculosAtendidos) * 100;
            caminhonetesPercentual = ((double) caminhonetesAtendidos / veiculosAtendidos) * 100;
        }

        System.out.println("-- RELATÓRIO FINAL ---");
        System.out.printf("Veículos atendidos: %d%n", veiculosAtendidos);
        System.out.printf("Motos: %d (%.2f%%)%n", motosAtendidos, motosPercentual);
        System.out.printf("Carros: %d (%.2f%%)%n", carrosAtendidos, carrosPercentual);
        System.out.printf("Caminhonetes: %d (%.2f%%)%n\n", caminhonetesAtendidos, caminhonetesPercentual);
        System.out.printf("Faturamento bruto: R$ %.2f%n", faturamentoBruto);
        System.out.printf("Total de descontos: R$ %.2f%n", totalDescontos);
        System.out.printf("Faturamento líquido: R$ %.2f%n", faturamentoLiquido);
        System.out.printf("Valor médio: R$ %.2f%n", valorMedio);
        System.out.printf("Maior pagamento: R$ %.2f%n", maiorValor);

        sc.close();
    }
}