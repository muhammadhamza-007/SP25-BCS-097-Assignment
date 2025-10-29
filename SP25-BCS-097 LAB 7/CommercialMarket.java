public class CommercialMarket {
    private String name;
    private Shop[] shops;
    private int shopCount;

    public CommercialMarket(String name, int numberOfShops) {
        this.name = name;
        this.shops = new Shop[numberOfShops];
        this.shopCount = 0;
        initializeShops();
    }

    private void initializeShops() {
        for (int i = 0; i < shops.length; i++) {
            String id = name + "-S" + (i + 1);
            shops[i] = new Shop(id, 3000000);
            shopCount++;
        }
    }

    public Shop[] getShops() {
        return shops;
    }

    public String toString() {
        int available = 0;
        for (int i = 0; i < shopCount; i++) {
            if (!shops[i].isBooked()) available++;
        }
        return name + " Market | Shops: " + shopCount + " | Available: " + available;
    }
}
