import java.util.Scanner;

public class TabuadaInicioFimExerc42 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("----- Tabuada com início e fim -----");
        System.out.print("Digite o multiplicador: ");
        int numero = entrada.nextInt();
        System.out.print("Início: ");
        int inicio = entrada.nextInt();
        System.out.print("Fim: ");
        int fim = entrada.nextInt();
        System.out.println("\n");
        
        if (inicio < fim) {
            for(int i = inicio; i <= fim; i++){
                System.out.println(numero +" X "+ i +" = " + (numero * i));
            }
        }else{
            for(int i = inicio; i >= fim; i--){
                System.out.println(numero +" X "+ i +" = " + (numero * i));
            }
        }
        
        System.out.println("\n");
        entrada.close();
    }
}
