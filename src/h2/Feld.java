package h2;

public class Feld{

    private boolean boese;
    private char direction;

    public Feld(boolean boese, char direction){
        this.direction = direction;
        this.boese = boese;
    }

    public boolean isBoese(){
        return boese;
    }

    public void setDirection(char direction){
        this.direction = direction;
    }

    public void setBoese(boolean boese){
        this.boese = boese;
    }

    public char getDirection(){
        return direction;
    }
}