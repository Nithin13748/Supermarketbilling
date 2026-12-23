import java.util.ArrayList;

public class Billing {

    static class BillItem {

        Product product;
        int quantity;

        BillItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        double getAmount() {
            return product.price * quantity;
        }
    }

    ArrayList<BillItem> cart = new ArrayList<>();

    // Add product to cart
    public boolean addToCart(int id, int quantity) {

        Product p = ProductManagement.findProduct(id);

        if (p == null) {
            System.out.println("Product Not Found!");
            return false;
        }

        if (quantity <= 0 || quantity > p.quantity) {
            System.out.println("Insufficient Stock or Invalid Quantity!");
            return false;
        }

        p.quantity -= quantity;

        cart.add(new BillItem(p, quantity));

        System.out.println("Product Added to Cart Successfully!");

        return true;
    }

    // Calculate subtotal
    public double calculateTotal() {

        double total = 0;

        for (BillItem item : cart) {
            total += item.getAmount();
        }

        return total;
    }

    // Calculate discount
    public double calculateDiscount() {

        return calculateTotal() * 0.05;
    }

    // Calculate final amount
    public double getFinalAmount() {

        return calculateTotal() - calculateDiscount();
    }

    public ArrayList<BillItem> getCart() {

        return cart;
    }
}