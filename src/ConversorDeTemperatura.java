import javax.swing.JOptionPane;

public class task3 {

    //Crie um conversor que transforma entre °C, °F e Kelvin usando JOptionPane.

    //Requisitos:

    //Menu de conversão com showOptionDialog: "°C → °F", "°C → K", "°F → °C", "°F → K", "K → °C", "K → °F"
    //Validação: Kelvin não pode ser negativo (mostrar WARNING_MESSAGE se tentar converter um valor impossível)
    //Exibir resultado formatado com 2 casas decimais
    //Loop até usuário clicar "Sair"
    //Tratar entradas inválidas
    //Fórmulas:

    //°C → °F: (c * 9/5) + 32
    //°C → K: c + 273.15
    //°F → °C: (f - 32) * 5/9
    //°F → K: (f - 32) * 5/9 + 273.15
    //K → °C: k - 273.15
    //K → °F: (k - 273.15) * 9/5 + 32

    public static void main(String[] args) {
        String[] opcoes = {
                "Sair",
                "°C → °F",
                "°C → K",
                "°F → °C",
                "°F → K",
                "K → °C",
                "K → °F"
        };

        while (true) {
            int escolha = JOptionPane.showOptionDialog(
                    null,
                    "Escolha uma conversão:",
                    "Conversor de Temperatura",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]
            );

            if (escolha == 0) {
                break;
            }

            String valorStr = JOptionPane.showInputDialog("Digite o valor da temperatura:");
            if (valorStr == null) {
                continue;
            }

            try {
                double valor = Double.parseDouble(valorStr);
                double resultado = 0;

                switch (escolha) {
                    case 1:
                        resultado = (valor * 9 / 5) + 32;
                        break;
                    case 2:
                        resultado = valor + 273.15;
                        break;
                    case 3:
                        resultado = (valor - 32) * 5 / 9;
                        break;
                    case 4:
                        resultado = (valor - 32) * 5 / 9 + 273.15;
                        break;
                    case 5:
                        if (valor < 0) {
                            JOptionPane.showMessageDialog(null, "Kelvin não pode ser negativo!", "Aviso", JOptionPane.WARNING_MESSAGE);
                            continue;
                        }
                        resultado = valor - 273.15;
                        break;
                    case 6:
                        if (valor < 0) {
                            JOptionPane.showMessageDialog(null, "Kelvin não pode ser negativo!", "Aviso", JOptionPane.WARNING_MESSAGE);
                            continue;
                        }
                        resultado = (valor - 273.15) * 9 / 5 + 32;
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opção inválida!", "Erro", JOptionPane.ERROR_MESSAGE);
                        continue;
                }

                JOptionPane.showMessageDialog(null, "Resultado: " + String.format("%.2f", resultado), "Resultado", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida! Digite apenas números.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}


