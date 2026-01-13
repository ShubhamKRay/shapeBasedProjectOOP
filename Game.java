
package shapeBasedProject;
import java.util.*;
public class Game {
	Scanner sc=new Scanner(System.in);
	{
		System.out.println("!!====Game Has Started====!!");
	}
	public void selectShape() {
		System.out.println("Press 1 For==>2D Shape");
		System.out.println("Press 2 For==>3D Shape");
		int choice=sc.nextInt();
		if(choice==1) {
			System.out.println("You have selected 2D Shape");
			TwoDShape t1=selectTwoDShape();
			t1.area();
			t1.perimeter();
		}else if(choice==2) {
			System.out.println("You have selected 3D Shape");
			ThreeDShape t1=selectThreeDShape();
			t1.volume();
			t1.lsa();
			t1.tsa();
		}else {
			System.out.println("You have Entered Invalid Choice!");
			selectShape();
		}
	}
	
	public TwoDShape   selectTwoDShape() {
		System.out.println("Press 1 For==>Circle");
		System.out.println("Press 2 For==>Rectangle");
		int choice=sc.nextInt();
		if(choice==1) {
			System.out.println("You have selected Circle");
			System.out.println("Enter the Radius: ");
			double r=sc.nextDouble();
		return new Circle(r);
		}else if(choice==2) {
			System.out.println("You have selected Rectangle");
			System.out.println("Enter the Length: ");
			double l=sc.nextDouble();
			System.out.println("Enter the Width: ");
			double w=sc.nextDouble();
		return new Rectangle(l,w);
		}
		else {
			System.out.println("You have enterd Invalid Choice!");
		return selectTwoDShape();
		}
	}
	
	public ThreeDShape selectThreeDShape() {
		System.out.println("Press 1 For==>Cylinder");
		int choice=sc.nextInt();
		if(choice==1) {
			System.out.println("You have selected Cylinder");
			System.out.println("Enter the Radius: ");
			double r=sc.nextDouble();
			System.out.println("Enter the Height: ");
			double h=sc.nextDouble();
			Cylinder c1=new Cylinder(r,h);
		return new Cylinder(r,h);
		}else {
			System.out.println("You have enterd Invalid Choice!");
		return selectThreeDShape();
		}
	}
	

}





