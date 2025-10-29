public class PlotDemo {
    public static void main(String[] args) {
        Plot p1 = new Plot("3-007",PlotType.RES_1_KANAL,ShapeType.L_SHAPE,40,50,12,34);
	System.out.println("|-----------Before Booking /Cancellation------------|");
        System.out.println(p1);
	System.out.println("------After Booking------");
        p1.bookPlot();
	System.out.println(p1);
        System.out.println("------After cancellation------");
        p1.cancelBooking();
	System.out.println(p1);

    }
}
