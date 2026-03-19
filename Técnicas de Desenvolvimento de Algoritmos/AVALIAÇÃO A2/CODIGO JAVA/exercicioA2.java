// 1) CALCULO DO CONSUMO DE COMBUSTIVEL

import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a distância percorrida (km): ");
        double distancia = sc.nextDouble();

        System.out.print("Digite a quantidade de combustível gasto (litros): ");
        double combustivel = sc.nextDouble();

        double consumo = distancia / combustivel;

        System.out.println("Consumo médio: " + consumo + " km/l");

        sc.close();
    }
}

// 2) APROVAÇÃO DE EMPRESTIMO

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o salário do cliente: ");
        double salario = sc.nextDouble();

        System.out.print("Digite a quantidade de pendências: ");
        int pendencias = sc.nextInt();

        if (salario > 2500 && pendencias <= 2) {
            System.out.println("Empréstimo aprovado!");
        } else {
            System.out.println("Empréstimo negado!");
        }

        sc.close();
    }
}


// 3) DESCONTO DE 10% EM PRODUTOS

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor do produto: R$ ");
        double valor = sc.nextDouble();

        double desconto = valor * 0.10;
        double valorFinal = valor - desconto;

        System.out.println("Valor final com desconto: R$ " + valorFinal);

        sc.close();
    }
}


// 4) MENU DE LANCHES 

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== MENU ===");
        System.out.println("1 - Hambúrguer");
        System.out.println("2 - Cachorro-quente");
        System.out.println("3 - Batata frita");
        System.out.print("Escolha uma opção: ");
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1 -> System.out.println("Hambúrguer - R$ 15.00");
            case 2 -> System.out.println("Cachorro-quente - R$ 12.00");
            case 3 -> System.out.println("Batata frita - R$ 10.00");
            default -> System.out.println("Opção inválida!");
        }

        sc.close();
    }
}


// 5) IMPRESSÃO DE NUMEROS 

public class Exercicio5 {
    public static void main(String[] args) {
        for (int i = 1; i <= 50; i++) {
            System.out.println(i);
        }

        for (int j = 52; j <= 100; j += 2) {
            System.out.println(j);
        }
    }
}


// 6) SOMA

import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um valor inteiro positivo n: ");
        int n = sc.nextInt();

        double soma = 0;
        for (int i = 1; i <= n; i++) {
            soma += 1.0 / i;
        }

        System.out.println("Soma S = " + soma);
        sc.close();
    }
}


// 7) CONTAR POSITIVOS, NEGATIVOS E MENOR VALOR 

import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int positivos = 0, negativos = 0;
        double menor = Double.MAX_VALUE;

        System.out.print("Quantos valores deseja informar? ");
        int qtd = sc.nextInt();

        for (int i = 1; i <= qtd; i++) {
            System.out.print("Digite o valor " + i + ": ");
            double valor = sc.nextDouble();

            if (valor > 0) positivos++;
            else negativos++;

            if (valor < menor) menor = valor;
        }

        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Menor valor: " + menor);

        sc.close();
    }
}


// 8) SIMULAÇÃO DE EMPRESTIMOS COM JUROS SIMPLES

import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o salário do cliente: ");
        double salario = sc.nextDouble();

        System.out.print("Digite a quantidade de pendências: ");
        int pendencias = sc.nextInt();

        if (salario > 2500 && pendencias <= 2) {
            System.out.print("Digite o valor do empréstimo: ");
            double valor = sc.nextDouble();

            System.out.print("Digite o número de parcelas: ");
            int parcelas = sc.nextInt();

            double juros = valor * 0.9 * parcelas / 100;
            double total = valor + juros;
            double valorParcela = total / parcelas;

            System.out.println("Valor total a pagar: R$ " + total);
            System.out.println("Valor de cada parcela: R$ " + valorParcela);
        } else {
            System.out.println("Empréstimo negado.");
        }

        sc.close();
    }
}


// 9) CALCULO DE IMC 

import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o peso (kg): ");
        double peso = sc.nextDouble();

        System.out.print("Digite a altura (m): ");
        double altura = sc.nextDouble();

        System.out.print("Digite o sexo (M/F): ");
        String sexo = sc.next().toUpperCase();

        double imc = peso / (altura * altura);
        String condicao = "";

        if (sexo.equals("F")) {
            if (imc < 19.1) condicao = "Abaixo do peso";
            else if (imc <= 25.8) condicao = "No peso normal";
            else if (imc <= 27.3) condicao = "Marginalmente acima do peso";
            else if (imc <= 32.3) condicao = "Acima do peso ideal";
            else condicao = "Obesa";
        } else {
            if (imc < 20.7) condicao = "Abaixo do peso";
            else if (imc <= 26.4) condicao = "No peso normal";
            else if (imc <= 27.8) condicao = "Marginalmente acima do peso";
            else if (imc <= 31.1) condicao = "Acima do peso ideal";
            else condicao = "Obeso";
        }

        System.out.println("IMC: " + imc);
        System.out.println("Condição: " + condicao);

        sc.close();
    }
}


// 10 MEDIA DE ALTURA DE HOMENS E MULHERES 

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double somaH = 0, somaM = 0;
        int contH = 0, contM = 0;

        System.out.print("Quantas pessoas deseja informar? ");
        int qtd = sc.nextInt();

        for (int i = 1; i <= qtd; i++) {
            System.out.print("Sexo (M/F): ");
            String sexo = sc.next().toUpperCase();
            System.out.print("Altura: ");
            double altura = sc.nextDouble();

            if (sexo.equals("M")) {
                somaH += altura;
                contH++;
            } else {
                somaM += altura;
                contM++;
            }
        }

        System.out.println("Altura média dos homens: " + (somaH / contH));
        System.out.println("Altura média das mulheres: " + (somaM / contM));

        sc.close();
    }
}


// 11) NOTAS E FALTAS DOS ALUNOS 

import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int aprovados = 0, exame = 0, reprovados = 0;
        double somaNotas = 0;

        for (int i = 1; i <= 20; i++) {
            System.out.println("Aluno " + i);
            System.out.print("Nota: ");
            double nota = sc.nextDouble();
            System.out.print("Faltas: ");
            int faltas = sc.nextInt();

            double frequencia = 100 - (faltas * 100.0 / 60);

            if (nota >= 6 && frequencia >= 75) aprovados++;
            else if (nota >= 3) exame++;
            else reprovados++;

            somaNotas += nota;
        }

        System.out.println("Aprovados: " + aprovados);
        System.out.println("Exame: " + exame);
        System.out.println("Reprovados: " + reprovados);
        System.out.println("Média da turma: " + (somaNotas / 20));

        sc.close();
    }
}


// 12) PESQUISA DE: IDADE, SEXO E SALARIO

import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double somaIdade = 0, somaSalHomens = 0;
        int totalPessoas = 0, homens = 0, mulheresSalarioBaixo = 0;

        while (true) {
            System.out.print("Digite a idade (negativa para encerrar): ");
            int idade = sc.nextInt();
            if (idade < 0) break;

            System.out.print("Sexo (M/F): ");
            String sexo = sc.next().toUpperCase();

            System.out.print("Salário: R$ ");
            double salario = sc.nextDouble();

            somaIdade += idade;
            totalPessoas++;

            if (sexo.equals("M")) {
                somaSalHomens += salario;
                homens++;
            } else if (sexo.equals("F") && salario < 600) {
                mulheresSalarioBaixo++;
            }
        }

        System.out.println("\nMédia de idade do grupo: " + (somaIdade / totalPessoas));
        if (homens > 0)
            System.out.println("Média salarial dos homens: R$ " + (somaSalHomens / homens));
        else
            System.out.println("Nenhum homem informado.");
        System.out.println("Mulheres com salário abaixo de R$600: " + mulheresSalarioBaixo);

        sc.close();
    }
}
