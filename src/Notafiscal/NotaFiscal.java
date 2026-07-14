package Notafiscal;

public class NotaFiscal {
    public double subtotal;
    private double desconto = 0;
    private double frete = 0;
    private double totall = 0;

    public void total() {
        if (subtotal > 0) {
            if (subtotal < 100) {
                frete += 25;
                totall =  subtotal + 25;
            } else if (subtotal < 200) {
                frete += 25;
                desconto = subtotal * 0.05;
                totall =  subtotal - desconto + 25;
            } else if (subtotal >= 200) {
                desconto = subtotal * 0.10;
                totall = subtotal - desconto;
            }
        }
        System.out.printf("================================%n" +
                "          NOTA FISCAL%n" +
                "================================%n" +
                "SUBTOTAL: %.2f%n" +
                "DESCONTO: %.2f%n" +
                "FRETE: %.2f%n" +
                "TOTAL: %.2f%n" +
                "================================", subtotal, desconto, frete, totall);
    }
}
