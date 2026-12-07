public class Main {
    public static void main(String[] args) {

        double buy = 1015000;
        double profit = 0.3;
        double tax = 0.1;

        double price;
        double salesTax;
        double purchaseTax;
        double payment;

        price = buy * (1 + profit);

        salesTax = price * tax;

        purchaseTax = buy * tax;

        payment = salesTax - purchaseTax;

        System.out.printf("매입원가 : %.0f원\n", buy);
        System.out.printf("판매가격 : %.0f원\n", price);
        System.out.printf("매출세액 : %.0f원\n", salesTax);
        System.out.printf("매입세액 : %.0f원\n", purchaseTax);
        System.out.printf("납부세액 : %.0f원\n", payment);
    }
}