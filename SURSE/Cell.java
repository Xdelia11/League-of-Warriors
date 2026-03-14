public class Cell {
    private int Ox;
    private int Oy;
    private CellEntityType cellType;
    private int vizitat; //daca e 1 e vizitat, daca e 0 e nevizitat

    public Cell(int Ox, int Oy, CellEntityType cellType, int vizitat) {
        this.Ox = Ox;
        this.Oy = Oy;
        this.cellType = cellType;
        this.vizitat = vizitat;
    }

    public int getOx() {
        return Ox;
    }

    public int getOy() {
        return Oy;
    }

    public CellEntityType getCellType() {
        return cellType;
    }

    public void setCellType(CellEntityType cellType) {
        this.cellType = cellType;
    }


    public void setVizitat(int vizitat) {
        this.vizitat = vizitat;
    }

    public int getVizitat() {
        return vizitat;
    }
}
