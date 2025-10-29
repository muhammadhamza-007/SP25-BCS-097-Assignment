public class Park {
    private String name;
    private ShapeType shape;
    private double width;
    private double depth;
    private double area;

    public Park(String name, ShapeType shape, double width, double depth) {
        this.name = name;
        this.shape = shape;
        this.width = width;
        this.depth = depth;
        computeArea();
    }

    private void computeArea() {
        if (shape == ShapeType.RECTANGLE) {
            area = width * depth;
        } else {
            area = 0;
        }
    }

    public String toString() {
        return name + " Park | Shape: " + shape + " | Area: " + area + " su";
    }
}
