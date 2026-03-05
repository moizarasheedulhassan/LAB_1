public class RectangleTest{
    public static void main(String args[]){
     Rectangle r1=new Rectangle();
     Rectangle r2=new Rectangle();
     //Printing values
     System.out.println(r1.length);
     System.out.println(r2.width);
     //Area Function call
     double area=r1.calArea();
     System.out.println("Area of Rectangle " + area);
     //Perimeter Function call
     double perimeter=r1.calPerimeter();
    System.out.println("Perimeter of Rectangle "+ perimeter);
    }
}