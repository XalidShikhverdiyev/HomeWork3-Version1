package shapeandarea;

public class Circle extends Shape{
    private double line;

    public Circle(double line) {
        this.line = line;
    }

    public double getLine() {
        return line;
    }

    public void setLine(double line) {
        this.line = line;
    }

    @Override
    public String calculateArea(){
        return "area is:" + getLine() * 3.14;
    }
}
