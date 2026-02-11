package sistemasopera;

import javax.swing.JOptionPane;

public class lista1exerc3 {

    public static void main(String[] args) {

        Metodos3 m = new Metodos3();

        int n = Integer.parseInt(JOptionPane.showInputDialog("Digite o tamanho do vetor (máximo 100):"));

        while (n <= 0 || n > 100) {
            n = Integer.parseInt(JOptionPane.showInputDialog("Valor inválido. Digite um valor entre 1 e 100:"));
        }

        int[] vetor = new int[n];

        for (int i = 0; i < n; i++) {
            vetor[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor da posição " + i + ":"));
        }

        String resultado = m.fverificavet(vetor);

        // Exibe em janela
        JOptionPane.showMessageDialog(null, resultado);
    }
}
