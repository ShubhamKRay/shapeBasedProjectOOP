package shapeBasedProject;

public interface Shape {

	default public void rotate() {
		System.out.println("Rotate Shape");
	}
	
}
