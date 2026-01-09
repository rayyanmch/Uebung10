package h2;

public class Spielstein {

    private int currentRow;
    private int currentCol;
    private Spielbrett brett;

    public Spielstein(Spielbrett brett, int indexRow, int indexCol){
        this.brett = brett;
        this.currentRow = indexRow;
        this.currentCol = indexCol;
    }

    public int getCurrentRow(){
        return currentRow;
    }

    public void setCurrentRow(int currentRow){
        this.currentRow = currentRow;
    }

    public int getCurrentCol(){
        return currentCol;
    }

    public void setCurrentCol(int currentCol){
        this.currentCol = currentCol;
    }

    public Spielbrett getBrett(){
        return brett;
    }

    public void setBrett(Spielbrett brett){
        this.brett = brett;
    }

    private boolean movesOut(){
        char d = brett.getBrett()[currentRow][currentCol].getDirection();

        return (d == 'U' && currentRow == 0) || (d == 'D' && currentRow == brett.getDim() - 1) || (d == 'L' && currentCol == 0) || (d == 'R' && currentCol == brett.getDim() - 1);
    }

    public void go(int n){
        for (int i = 0; i < n; i++){
            Feld current = brett.getBrett()[currentRow][currentCol];

            if (current.isBoese() || movesOut()){
                continue;
            }

            switch (current.getDirection()){
                case 'U': currentRow--; break;
                case 'D': currentRow++; break;
                case 'L': currentCol--; break;
                case 'R': currentCol++; break;
            }
        }
    }
}