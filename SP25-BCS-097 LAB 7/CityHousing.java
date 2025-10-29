public class CityHousing {
    private String cityName;
    private HousingSociety[] societies;
    private int societyCount;

    public CityHousing(String cityName) {
        this.cityName = cityName;
        this.societies = new HousingSociety[2];
        this.societyCount = 0;
        preloadSocieties();
    }

    private void preloadSocieties() {
        addSociety(new HousingSociety("LDA Avenue 1"));
        addSociety(new HousingSociety("LDA Avenue 2"));
    }

    public void addSociety(HousingSociety s) {
        if (societyCount == societies.length) {
            HousingSociety[] temp = new HousingSociety[societies.length + 1];
            for (int i = 0; i < societyCount; i++) temp[i] = societies[i];
            societies = temp;
        }
        societies[societyCount] = s;
        societyCount++;
    }

    public HousingSociety findSociety(String name) {
        for (int i = 0; i < societyCount; i++) {
            if (societies[i].getName().equalsIgnoreCase(name)) return societies[i];
        }
        return null;
    }

    public boolean bookPlot(String society, String block, String plotId) {
        HousingSociety s = findSociety(society);
        if (s != null) return s.bookPlot(block, plotId);
        return false;
    }

    public boolean cancelPlot(String society, String block, String plotId) {
        HousingSociety s = findSociety(society);
        if (s != null) return s.cancelPlot(block, plotId);
        return false;
    }

    // Finds first available 1 Kanal CornerPlot
    public void findFirstAvailableCorner1Kanal() {
        for (int i = 0; i < societyCount; i++) {
            HousingSociety s = societies[i];
            Block[] blocks = s.getBlocks();
            for (int b = 0; b < 3; b++) {
                Plot[][] plots = blocks[b].getPlots();
                for (int x = 0; x < plots.length; x++) {
                    for (int y = 0; y < plots[x].length; y++) {
                        Plot p = plots[x][y];
                        if (!p.isBooked() && p instanceof CornerPlot &&
                            p.getType() == PlotType.RES_1_KANAL) {
                            System.out.println("First available 1 Kanal CornerPlot: " +
                                s.getName() + " > Block " + blocks[b].getName() +
                                " > Plot " + p.getId() + " (" + p + ")");
                            return;
                        }
                    }
                }
            }
        }
        System.out.println("No available 1 Kanal CornerPlot found.");
    }

    public void printCityLayout() {
        System.out.println("\n*** " + cityName + " ***");
        for (int i = 0; i < societyCount; i++) {
            societies[i].printSocietyLayout();
        }
    }
}
