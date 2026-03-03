public class Rectangle
{
private double length;
private double width;
public Rectangle(double length,double width)
{
this.length=length;
this.width=width;
}
public double calculateArea()
{
return length*width;
}
public static void main(String[]args)
{
Rectangle rectangle=new Rectangle(13.0,3.0);
double area=rectangle.calculateArea();
System.out.println("The area of the rectangle is:"+area);
}
}
