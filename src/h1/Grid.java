package h1;

public class Grid {

    private Cell[][] gridArray;

    public Grid(Cell[] cells, int gridRows, int gridCols) {
        gridArray = new Cell[gridRows][gridCols];

        for (int row = 0; row < gridRows; row++) {
            for (int col = 0; col < gridCols; col++) {
                gridArray[row][col] = new Cell(row, col);
            }
        }

        for (Cell cell : cells) {
            int row = cell.getIndexRow();
            int col = cell.getIndexCol();
            if (row >= 0 && row < gridRows && col >= 0 && col < gridCols) {
                gridArray[row][col].setAlive(true);
            }
        }

        for (int row = 0; row < gridRows; row++) {
            for (int col = 0; col < gridCols; col++) {
                gridArray[row][col].countLivingNeighbors(gridArray);
            }
        }
    }

    public Cell[][] getGridArray() {
        return gridArray;
    }

    public void setGridArray(Cell[][] gridArray) {
        this.gridArray = gridArray;
    }

    public void computeNextGen() {
        for (int row = 0; row < gridArray.length; row++) {
            for (int col = 0; col < gridArray[0].length; col++) {
                gridArray[row][col].countLivingNeighbors(gridArray);
            }
        }

        for (int row = 0; row < gridArray.length; row++) {
            for (int col = 0; col < gridArray[0].length; col++) {
                gridArray[row][col].setAlive(
                        gridArray[row][col].isAliveNextGen()
                );
            }
        }
    }

    public void computeGeneration(int n) {
        for (int i = 0; i < n; i++) {
            computeNextGen();
        }
    }
}
