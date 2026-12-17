// Separate interface for 2D shapes
interface TwoDimensionalShapes{
    double area();
}

// Separate interface for 3D shapes
interface ThreeDimensionalShapes{
    double area();
    double volume(); 
}

class Square implements TwoDimensionalShapes{
    private double side;

    public Square(double side){
        this.side = side;
    }

    @Override
    public double area(){
        return side * side;
    }
}

class Rectangle implements TwoDimensionalShapes{
    private double length, width;

    public Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }

    @Override
    public double area(){
        return length * width;
    }
}

class Cube implements ThreeDimensionalShapes{
    private double side;

    public Cube(double side){
        this.side = side;
    }

    @Override
    public double area(){
        return 6 * side * side;
    }

    @Override
    public double volume(){
        return side * side * side;
    }
}

public class ISPFollowed{
    public static void main(String[] args) {
        TwoDimensionalShapes square    = new Square(4.8);
        TwoDimensionalShapes rectangle = new Rectangle(5, 17.5);
        ThreeDimensionalShapes cube      = new Cube(12);

        System.out.println("Area of the Square = " + square.area());
        System.out.println("Area of the Rectangle = " + rectangle.area());
        System.out.println("Area of the Cube = " + cube.area());

        System.out.println("Volume of the Cube = " + cube.volume());        
    }
}
