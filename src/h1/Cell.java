package h1;

public class Cell {


    private boolean alive;
    private boolean isAliveNextGen;
    private int indexCol;
    private int indexRow;
    private int numLivingNeighbors;

    public Cell(int indexRow, int indexCol, boolean alive)
    {
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = alive;
    }

    public Cell(int indexRow, int indexCol)
    {
        this.indexRow =  indexRow;
        this.indexCol = indexCol;
    }

    public int getIndexRow()
    {
        return indexRow;
    }

    public void setIndexRow(int indexRow)
    {
        this.indexRow = indexRow;
    }

    public int getIndexCol()
    {
        return indexCol;
    }

    public void setIndexCol(int indexCol)
    {
        this.indexCol = indexCol;
    }

    public boolean isAlive()
    {
        return alive;
    }

    public void setAlive(boolean alive)
    {
        this.alive = alive;
    }

    public int getNumLivingNeighbors()
    {
        return numLivingNeighbors;
    }

    public void setNumLivingNeighbors(int numLivingNeighbors)
    {
        this.numLivingNeighbors = numLivingNeighbors;
    }

    public boolean isAliveNextGen()
    {
        return isAliveNextGen;
    }

    public void setAliveNextGen(boolean aliveNextGen)
    {
        isAliveNextGen = aliveNextGen;
    }

    public void countLivingNeighbors(Cell[][] gridArray)
    {
        int count = 0;

        for (int row = indexRow - 1; row <= indexRow + 1; row++) {
            for (int col = indexCol - 1; col <= indexCol + 1; col++) {
                if (row == indexRow && col == indexCol) continue;

                if (row >= 0 && row < gridArray.length &&
                        col >= 0 && col < gridArray[0].length) {

                    if (gridArray[row][col].isAlive()) {
                        count++;
                    }
                }
            }
        }

        this.numLivingNeighbors = count;
        decideNextStatus();
    }

    private void decideNextStatus()
    {
        if(alive){
            isAliveNextGen = (numLivingNeighbors == 2 || numLivingNeighbors == 3);
        } else {
            isAliveNextGen = (numLivingNeighbors == 3);
        }
    }
}