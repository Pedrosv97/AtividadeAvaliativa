import java.util.Scanner;
import Notafiscal.NotaFiscal;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        NotaFiscal nf = new NotaFiscal();

        System.out.print("Digite o subtotal: ");
        nf.subtotal = input.nextDouble();

        nf.total();
    }
}