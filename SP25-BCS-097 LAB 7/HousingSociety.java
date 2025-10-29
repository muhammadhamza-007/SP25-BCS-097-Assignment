public class HousingSociety {
    private String name;
    private Block[] blocks;
    private int blockCount;

    public HousingSociety(String name) {
        this.name = name;
        this.blocks = new Block[3];
        this.blockCount = 0;
        preloadBlocks();
    }

    private void preloadBlocks() {
        addBlock(new Block("A"));
        addBlock(new Block("B"));
        addBlock(new Block("C"));
    }

    public void addBlock(Block b) {
        if (blockCount == blocks.length) {
            Block[] temp = new Block[blocks.length + 2];
            for (int i = 0; i < blockCount; i++) temp[i] = blocks[i];
            blocks = temp;
        }
        blocks[blockCount] = b;
        blockCount++;
    }

    public Block findBlock(String name) {
        for (int i = 0; i < blockCount; i++) {
            if (blocks[i].getName().equalsIgnoreCase(name)) return blocks[i];
        }
        return null;
    }

    public boolean bookPlot(String blockName, String plotId) {
        Block b = findBlock(name);
        if (b != null) {
            Plot p = b.findPlotById(plotId);
            if (p != null) return p.bookPlot();
        }
        return false;
    }

    public boolean cancelPlot(String name, String plotId) {
        Block b = findBlock(name);
        if (b != null) {
            Plot p = b.findPlotById(plotId);
            if (p != null) return p.cancelBooking();
        }
        return false;
    }

    public void printSocietyLayout() {
        System.out.println("\n### " + name + " ###");
        for (int i = 0; i < blockCount; i++) {
            blocks[i].printLayout();
        }
    }

    public void printSocietyDetails() {
        System.out.println("\n=== " + name + " ===");
        for (int i = 0; i < blockCount; i++) {
            blocks[i].printDetails();
        }
    }

    public Block[] getBlocks() {
        return blocks;
    }

    public String getName() {
        return name;
    }
}
