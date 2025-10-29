public class Block {
    private String name;
    private Plot[][] streets;
    private int[] streetLengths = {10, 11, 12, 13, 14};
    private Park[] parks;
    private int parkCount;
    private CommercialMarket market;

    public Block(String blockName) {
        this.name = blockName;
        buildStreets();
        addAmenities();
    }

    private void buildStreets() {
        streets = new Plot[5][];
        for (int i = 0; i < 5; i++) {
            int plotsInStreet = streetLengths[i];
            streets[i] = new Plot[plotsInStreet];
            for (int j = 0; j < plotsInStreet; j++) {
                int streetNo = i + 1;
                int plotNo = j + 1;
                String id = streetNo + "-" + String.format("%03d", plotNo);

                PlotType type = getPlotTypeByStreet(streetNo);
                ShapeType shape = getShapeByStreet(streetNo);

                boolean isParking = (plotNo % 5 == 0);
                boolean isCorner = (streetNo <= 3 && plotNo % 4 == 0);

                if (isParking) {
                    streets[i][j] = new Plot(id, PlotType.PARKING, ShapeType.RECTANGLE, 10, 10);
                } else if (isCorner) {
                    streets[i][j] = new CornerPlot(id, type, shape, 40, 30, 50);
                } else {
                    if (shape == ShapeType.RECTANGLE)
                        streets[i][j] = new Plot(id, type, shape, 40, 50);
                    else if (shape == ShapeType.TRAPEZOID)
                        streets[i][j] = new Plot(id, type, shape, 30, 40, 50);
                    else
                        streets[i][j] = new Plot(id, type, shape, 20, 30, 10, 20);
                }
            }
        }
    }

    private PlotType getPlotTypeByStreet(int street) {
        if (street == 1) return PlotType.RES_5_MARLA;
        if (street == 2) return PlotType.RES_10_MARLA;
        if (street == 3) return PlotType.RES_1_KANAL;
        if (street == 4) return PlotType.COMM_SHOP;
        return PlotType.COMM_OFFICE;
    }

    private ShapeType getShapeByStreet(int street) {
        if (street == 3) return ShapeType.TRAPEZOID;
        return ShapeType.RECTANGLE;
    }

    private void addAmenities() {
        parks = new Park[2];
        parks[0] = new Park(name + " Park 1", ShapeType.RECTANGLE, 60, 40);
        parks[1] = new Park(name + " Park 2", ShapeType.RECTANGLE, 50, 30);
        parkCount = 2;

        market = new CommercialMarket(name + " Market", 15);
    }

    public Plot findPlotById(String id) {
        for (int i = 0; i < streets.length; i++) {
            for (int j = 0; j < streets[i].length; j++) {
                if (streets[i][j].getId().equals(id)) {
                    return streets[i][j];
                }
            }
        }
        System.out.println("No plot found with ID: " + id);
        return null;
    }

    public void printLayout() {
        System.out.println("Block " + name + " Layout:");
        for (int i = 0; i < streets.length; i++) {
            System.out.print("Street " + (i + 1) + ": ");
            for (int j = 0; j < streets[i].length; j++) {
                System.out.print(streets[i][j].isBooked() ? "X " : "A ");
            }
            System.out.println();
        }
    }

    public void printDetails() {
        System.out.println("\n--- Block " + name + " Details ---");
        for (int i = 0; i < streets.length; i++) {
            for (int j = 0; j < streets[i].length; j++) {
                System.out.println(streets[i][j]);
            }
        }
        System.out.println("\nAmenities:");
        for (int i = 0; i < parkCount; i++) {
            System.out.println("  " + parks[i]);
        }
        System.out.println("  " + market);
    }

    public Park[] getParks() {
        return parks;
    }

    public CommercialMarket getMarket() {
        return market;
    }

    public String getName() {
        return name;
    }

    public Plot[][] getPlots() {
        return streets;
    }
}
