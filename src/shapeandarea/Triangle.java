package shapeandarea;

public class Triangle extends Shape{
    private double line1;
    private double height;

    public Triangle(double line1, double height) {
        this.line1 = line1;
        this.height = height;
    }

    public double getLine1() {
        return line1;
    }

    public void setLine1(double line1) {
        this.line1 = line1;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public String calculateArea(){
        return "area is:" + getLine1() * getHeight();
    }
}
