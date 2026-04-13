import javax.swing.JOptionPane;

public class Fatorial_inteiro {

    public static void main(String[] args) {

        int fat = 1;
        int n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro:"));
        int original = n; 

        while (n > 0) {
            fat = fat * n;
            n--;
        }

        System.out.println("O fatorial de " + original + " é " + fat);
    }
}