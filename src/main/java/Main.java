/*import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double salario, prestacao, limite;
        
        System.out.print("Digite o salário bruto: ");
        salario = sc.nextDouble();
        
        System.out.print("Digite o valor da prestação: ");
        prestacao = sc.nextDouble();
        
        // Calcula 30% do salário
        limite = salario * 0.30;
        
        if (prestacao <= limite) {
            System.out.println("Empréstimo CONCEDIDO.");
        } else {
            System.out.println("Empréstimo NÃO concedido.");
        }

          
    }
}
*/

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
     
        double salario,prestacao,limite;
        
        salario = Double.parseDouble(JOptionPane.showInputDialog("Digite o salario: "));
        prestacao = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor da prestacao: "));
        
        limite = salario * 0.30;
      
        if ( prestacao <= limite){
            JOptionPane.showMessageDialog(null,"Emprestimo Concedido!");
        }else{
            JOptionPane.showMessageDialog(null,"Emprestimo Nao Concedido!");
        }
        }
    }