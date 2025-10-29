public class CornerPlot extends Plot {
    private double width2;
    private double cornerPremium;

    public CornerPlot(String id, PlotType type, ShapeType shape, double width, double width2, double depth) {
        super(id, type, shape, width, depth);
        this.width2 = width2;
        this.cornerPremium = 0.08; // 8% premium
        applyCornerPremium();
    }

    private void applyCornerPremium() {
        double basePrice = getPrice();
        double newPrice = basePrice + (basePrice * cornerPremium);
        try {
            java.lang.reflect.Field field = Plot.class.getDeclaredField("price");
            field.setAccessible(true);
            field.set(this, newPrice);
        } catch (Exception e) {
            // ignore reflection issues
        }
    }

    public String toString() {
        return super.toString() + " (Corner Plot +8%)";
    }
}
