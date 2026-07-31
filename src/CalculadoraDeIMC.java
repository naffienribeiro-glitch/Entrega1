import javax.swing.JOptionPane;

public class task2 {

    //Crie um programa que calcula o IMC e exibe a categoria com cor correspondente usando HTML no JOptionPane.

//Requisitos:

//Capturar nome, peso (double) e altura (double) via showInputDialog
//Calcular IMC = peso / (altura * altura)
//Exibir resultado com categoria e cor (verde=normal, vermelho=obeso, laranja=sobrepeso, azul=abaixo do peso)
//Usar showMessageDialog com HTML formatado
//Tratar NumberFormatException com mensagem de erro
//Tabela de categorias:

//IMC	Categoria	Cor HTML
//< 18.5	Abaixo do peso	#3b82f6 (azul)
//18.5 – 24.9	Peso normal	#16a34a (verde)
//25.0 – 29.9	Sobrepeso	#f97316 (laranja)
//≥ 30.0	Obesidade	#dc2626 (vermelho)

    public static void main(String[] args) {
        String nome = JOptionPane.showInputDialog("Digite seu nome:");
        String pesoStr = JOptionPane.showInputDialog("Digite seu peso (kg):");
        String alturaStr = JOptionPane.showInputDialog("Digite sua altura (m):");

        if (nome == null || pesoStr == null || alturaStr == null) {
            return;
        }

        try {
            double peso = Double.parseDouble(pesoStr);
            double altura = Double.parseDouble(alturaStr);
            double imc = peso / (altura * altura);

            String categoria;
            String cor;

            if (imc < 18.5) {
                categoria = "Abaixo do peso";
                cor = "#3b82f6";
            } else if (imc < 25.0) {
                categoria = "Peso normal";
                cor = "#16a34a";
            } else if (imc < 30.0) {
                categoria = "Sobrepeso";
                cor = "#f97316";
            } else {
                categoria = "Obesidade";
                cor = "#dc2626";
            }

            String mensagem = "<html><body style='color:" + cor + ";'>"
                    + "Olá, " + nome + "!<br>"
                    + "Seu IMC é: " + String.format("%.2f", imc) + "<br>"
                    + "Categoria: <b>" + categoria + "</b>"
                    + "</body></html>";

            JOptionPane.showMessageDialog(null, mensagem, "Resultado do IMC", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro: Por favor, insira valores numéricos válidos para peso e altura.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }
}
