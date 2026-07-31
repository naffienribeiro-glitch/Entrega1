//Crie uma calculadora que usa showOptionDialog para selecionar a operação e showInputDialog para os dois números. Exiba o resultado com HTML colorido.

//Requisitos:

//Operações: adição, subtração, multiplicação, divisão
//Divisão por zero deve abrir um ERROR_MESSAGE
//O resultado deve ser exibido com showMessageDialog usando HTML: número azul, operação em negrito
//Loop infinito com botão "Sair"

import javax.swing.JOptionPane;

public class task1 {
    public static void main(String[] args) {
        String[] opcoes = {"Sair", "Adição", "Subtração", "Multiplicação", "Divisão"};

        while (true) {
            int escolha = JOptionPane.showOptionDialog(
                    null,
                    "Escolha uma operação:",
                    "Calculadora",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]
            );

            if (escolha == 0) {
                break;
            }

            String input1 = JOptionPane.showInputDialog("Digite o primeiro número:");
            String input2 = JOptionPane.showInputDialog("Digite o segundo número:");

            if (input1 == null || input2 == null) {
                continue;
            }

            try {
                double num1 = Double.parseDouble(input1);
                double num2 = Double.parseDouble(input2);
                double resultado = 0;
                String operacao = "";

                switch (escolha) {
                    case 1:
                        resultado = num1 + num2;
                        operacao = "+";
                        break;
                    case 2:
                        resultado = num1 - num2;
                        operacao = "-";
                        break;
                    case 3:
                        resultado = num1 * num2;
                        operacao = "*";
                        break;
                    case 4:
                        if (num2 == 0) {
                            JOptionPane.showMessageDialog(null, "Erro: Divisão por zero!", "Erro", JOptionPane.ERROR_MESSAGE);
                            continue;
                        }
                        resultado = num1 / num2;
                        operacao = "/";
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Operação inválida!", "Erro", JOptionPane.ERROR_MESSAGE);
                        continue;
                }

                String mensagem = "<html><span style='color:blue;'>" + resultado + "</span> <b>" + operacao + "</b></html>";
                JOptionPane.showMessageDialog(null, mensagem, "Resultado", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Digite apenas números válidos!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

