public class Product1 {
    public static void main(String[] args) {
        Product laptop = new Product("C001", "Laptop", 500, 10);
        Product phone = new Product("C002", "Phone", 300, 5);

        System.out.println("Detailed Calculation:");
        laptop.showCalculation();
        phone.showCalculation();
    }
}

class Product {
    private String id;
    private String name;
    private double price;
    private double discount;

    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    public double priceAfterDiscount() {
        return price * (1 - discount / 100);
    }

    public double finalPrice() {
        return priceAfterDiscount() * 1.05;
    }

    public void showCalculation() {
        System.out.printf("ID: %s | %s original: %.1f, after discount: %.1f, final with VAT: %.2f%n",
                id, name, price, priceAfterDiscount(), finalPrice());



}

}
