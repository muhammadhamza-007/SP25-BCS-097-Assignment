public class Shop {
    private String id;
    private double price;
    private boolean isBooked;

    public Shop(String id, double price) {
        this.id = id;
        this.price = price;
        this.isBooked = false;
    }

    public boolean bookShop() {
        if (isBooked) return false;
        isBooked = true;
        return true;
    }

    public boolean cancelBooking() {
        if (!isBooked) return false;
        isBooked = false;
        return true;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public String getId() {
        return id;
    }

    public String toString() {
        String status = isBooked ? "Booked" : "Available";
        return "Shop " + id + " | Price: " + price + " PKR | " + status;
    }
}
