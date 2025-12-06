package GeoMetry;

public class Circle {
    double x, y, r;

    public void initializeVals(double valx, double valy, double valr) {
        this.x = valx;
        this.y = valy;
        this.r = valr;
    }

    public double calculateArea() {
        return Math.PI * Math.pow(this.r, 2);
    }

    public double calculatePerimeter() {
        return 2 * Math.PI * this.r;
    }

    public void displayInfo() {
        System.out.println("X = " + x + " Y = " + y + " R = " + r +
                " Area = " + calculateArea() +
                " Perimeter = " + calculatePerimeter());
    }

}
