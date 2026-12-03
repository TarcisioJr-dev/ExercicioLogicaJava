import java.util.Scanner;

public class TabuadaDeUmNumeroExerc41 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("----- Tabuada de um Número -----");
        System.out.print("Digite o Número da tabuada: ");
        int multi = entrada.nextInt();

        for(int cont = 1; cont <= 10; cont++){
            System.out.println(multi+" X "+cont+" = "+(multi*cont));
        }

        entrada.close();

    }
}
