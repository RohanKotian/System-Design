// Single interface for all shapes (Violates ISP)
interface Shapes{
    double findArea();
    double findVolume(); // 2D shapes don't have volume!
}

// Square is a 2D shape but is forced to implement volume()
class Square implements Shapes{
    private double side;

    public Square(double side){
        this.side = side;
    }

    @Override
    public double findArea(){
        return side * side;
    }

    @Override
    public double findVolume(){
        throw new UnsupportedOperationException("Volume not applicable for Square");
    }
}

// Rectangle is also a 2D shape but is forced to implement volume()
class Rectangle implements Shapes{
    private double length, width;

    public Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }

    @Override
    public double findArea(){
        return length * width;
    }

    // Unnecessary method
    @Override
    public double findVolume(){
        throw new UnsupportedOperationException("Volume not applicable for Rectangle");
    }
}

// Cube is a 3D shape, so it actually has a volume
class Cube implements Shapes{
    private double side;

    public Cube(double side){
        this.side = side;
    }

    @Override
    public double findArea(){
        return 6 * side * side;
    }

    @Override
    public double findVolume(){
        return side * side * side;
    }
}

public class ISPViolated{
    public static void main(String[] args) {
        Shapes square    = new Square(4.8);
        Shapes rectangle = new Rectangle(5, 17.5);
        Shapes cube      = new Cube(12);

        System.out.println("Area of the Square = " + square.findArea());
        System.out.println("Area of the Rectangle = " + rectangle.findArea());
        System.out.println("Area of the Cube = " + cube.findArea());

        System.out.println("Volume of the Cube = " + cube.findVolume());        
        
        try{
            System.out.println("Volume of the Square = " + square.findVolume());        
        }
        catch(UnsupportedOperationException e){
            System.out.println("Exception: " + e.getMessage());
        }

    }
}