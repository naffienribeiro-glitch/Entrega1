import javax.swing.JOptionPane;
public class task4 {

    //Crie um jogo onde o computador sorteia um número de 1 a 100 e o jogador deve adivinhar. Use JOptionPane para toda a interação.

//Requisitos:

//Número aleatório entre 1 e 100 com (int)(Math.random() * 100) + 1
//A cada tentativa: showInputDialog para a guess + showMessageDialog dizendo "Muito alto!" / "Muito baixo!" / "Acertou!"
//Contar tentativas e exibir ao final: "Você acertou em X tentativas!"
//Usar showConfirmDialog no final para perguntar se quer jogar novamente
//Classificar performance no final:
//- 1-3 tentativas: "🏆 Incrível!"

//- 4-6 tentativas: "⭐ Muito bom!"

//- 7-10 tentativas: "👍 Bom!"

//- 11+ tentativas: "💪 Continue praticando!"

    public static void main(String[] args) {
        int numeroSorteado = (int) (Math.random() * 100) + 1;
        int tentativas = 0;
        boolean acertou = false;

        while (!acertou) {
            String input = JOptionPane.showInputDialog("Adivinhe o número (1 a 100):");
            if (input == null) {
                break; // Usuário cancelou
            }

            try {
                int guess = Integer.parseInt(input);
                tentativas++;

                if (guess < numeroSorteado) {
                    JOptionPane.showMessageDialog(null, "Muito baixo!");
                } else if (guess > numeroSorteado) {
                    JOptionPane.showMessageDialog(null, "Muito alto!");
                } else {
                    acertou = true;
                    String performance;
                    if (tentativas <= 3) {
                        performance = "🏆 Incrível!";
                    } else if (tentativas <= 6) {
                        performance = "⭐ Muito bom!";
                    } else if (tentativas <= 10) {
                        performance = "👍 Bom!";
                    } else {
                        performance = "💪 Continue praticando!";
                    }
                    JOptionPane.showMessageDialog(null, "Acertou! Você acertou em " + tentativas + " tentativas!\n" + performance);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor, insira um número válido.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }

        int jogarNovamente = JOptionPane.showConfirmDialog(null, "Deseja jogar novamente?", "Jogar Novamente", JOptionPane.YES_NO_OPTION);
        if (jogarNovamente == JOptionPane.YES_OPTION) {
            main(args); // Reinicia o jogo
        }
    }



}
