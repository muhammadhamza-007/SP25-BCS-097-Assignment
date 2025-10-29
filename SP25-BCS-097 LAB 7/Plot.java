public class Plot {
    private String id;
    private PlotType type;
    private ShapeType shape;
    private double width;
    private double depth;
    private double front;
    private double back;
    private double w1;
    private double d1;
    private double w2;
    private double d2;
    private double area;
    private long basePrice;
    private boolean isBooked;

    public Plot(String id, PlotType type, ShapeType shape, double width, double depth) {
        this.id = id;
        this.type = type;
        this.shape = shape;
        this.width = width;
        this.depth = depth;
        this.front = width;
        this.back = width;
        this.isBooked = false;
        calculateArea();
        calculatePrice();
}

    public Plot(String id, PlotType type, ShapeType shape, double front, double back, double depth) {
        this.id = id;
        this.type = type;
        this.shape = shape;
        this.front = front;
        this.back = back;
        this.depth = depth;
        this.isBooked = false;
        calculateArea();
        calculatePrice();
}

    public Plot(String id, PlotType type, ShapeType shape, double w1, double d1, double w2, double d2) {
        this.id = id;
        this.type = type;
        this.shape = shape;
        this.w1 = w1;
        this.d1 = d1;
        this.w2 = w2;
        this.d2 = d2;
        this.isBooked = false;
        calculateArea();
        calculatePrice();
}

    public void calculateArea() {
        if (shape == ShapeType.RECTANGLE) {
            area = width * depth;
} else if (shape == ShapeType.TRAPEZOID) {
            area = ((front + back) / 2) * depth;
} else if (shape == ShapeType.L_SHAPE) {
            area = (w1 * d1) + (w2 * d2);
} else {
            area = 0;
}
}

    public void calculatePrice() {
        switch(type){
	
	case RES_5_MARLA:
	basePrice = 4000000L;
	break;
	
	case RES_10_MARLA:
	basePrice = 7500000L ;
	break;

	case RES_1_KANAL:
	basePrice = 14000000L;
	break;
	
	case COMM_SHOP:
	basePrice = 3000000L;
	break;

	case COMM_OFFICE:
	basePrice = 5000000L;
	break;
	
	case PARKING:
	basePrice = 200000L;
	break;

default:

	basePrice = 0;
}
}

    public boolean bookPlot() {
        if (isBooked) return false;
        isBooked = true;
        return true;
}

    public boolean cancelBooking() {
        if (!isBooked) return false;
        isBooked = false;
        return true;
}

    public String getId() {
        return id;
}

    public PlotType getType() {
        return type;
}

    public double getArea() {
        return area;
}

    public double getPrice() {
        return basePrice;
}

    public boolean isBooked() {
        return isBooked;
}

    public String toString() {
        String status;
if (isBooked) {
    status = "Booked";
} else {
    status = "Available";
}

        return (id + " || " + type + " || Area: " + area + " su || Price: " + basePrice + " PKR || " + status);
    }
}
