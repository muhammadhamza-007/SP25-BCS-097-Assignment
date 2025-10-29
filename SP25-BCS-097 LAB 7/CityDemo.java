public class CityDemo {
    public static void main(String[] args) {
        CityHousing lahore = new CityHousing("Lahore");

        lahore.printCityLayout();

        System.out.println("\nBooking plot 3-007 in LDA Avenue 1, Block A...");
        boolean booked = lahore.bookPlot("LDA Avenue 1", "A", "3-007");
        System.out.println("Booking successful? " + booked);

        System.out.println("Trying to book the same plot again...");
        booked = lahore.bookPlot("LDA Avenue 1", "A", "3-007");
        System.out.println("Booking successful? " + booked);

        System.out.println("Cancelling booking for 3-007...");
        boolean cancelled = lahore.cancelPlot("LDA Avenue 1", "A", "3-007");
        System.out.println("Cancelled? " + cancelled);

        System.out.println("\nLayout after booking/cancellation:");
        lahore.findSociety("LDA Avenue 1").findBlock("A").printLayout();

        System.out.println("\nSearching for first available 1 Kanal CornerPlot in Lahore:");
        lahore.findFirstAvailableCorner1Kanal();
    }
}
	