import java.util.Scanner;

public class ContagemAteLimiteExerc38 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("----- Contagem até um limite -----");
        System.out.print("Digite um limite: ");
        int limite = entrada.nextInt();
        System.out.println(" ");
        
        for(int cont = 1; cont <= limite; cont++){
            System.out.print(cont+" ");
        }
        System.out.println("\n");

        entrada.close();
    }
}
