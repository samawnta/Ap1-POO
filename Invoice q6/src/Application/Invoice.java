package Application;

public class Invoice extends Object {
    private String numberInvoice;
    private String description;
    private int amount;
    private double priceItem;

    public Invoice(String numberInvoice, String description, int amount, double priceItem) {
        this.numberInvoice = numberInvoice;
        this.description = description;
        setAmount(amount);
        setPriceItem(priceItem);
    }

    public double getInvoiceAmount(){
        return amount * priceItem;
    }

    public void setAmount(int amount) {
        if (amount < 0) {
            this.amount = 0;
            return;
        }
        this.amount = amount;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setNumberInvoice(String numberInvoice) {
        this.numberInvoice = numberInvoice;
    }

    public void setPriceItem(double priceItem) {
        if (priceItem < 0) {
            this.priceItem = 0.0;
            return;
        }
        this.priceItem = priceItem;
    }

    public int getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public String getNumberInvoice() {
        return numberInvoice;
    }

    public double getPriceItem() {
        return priceItem;
    }

    @Override
    public String toString() {
        return String.format("Number: %s | Description: %s | Quantity: %d | Price: %.2f | Invoice: %.2f", numberInvoice, description, amount, priceItem, getInvoiceAmount());
    }
}