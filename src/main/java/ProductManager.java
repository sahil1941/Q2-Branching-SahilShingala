public class ProductManager {


    public double calculateDiscount(double price, double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("percent out of range");
        }
        return price * (1.0 - percent / 100.0);
    }


    public double calculateDiscount(double price, double percent, double flatOff) {
        double afterPercent = calculateDiscount(price, percent);
        double result = afterPercent - flatOff;
        return result < 0 ? 0 : result;
    }

    public static void main(String[] args) {
        ProductManager pm = new ProductManager();
        System.out.println(pm.calculateDiscount(100, 15));           
        System.out.println(pm.calculateDiscount(100, 15, 10));       
    }
}
