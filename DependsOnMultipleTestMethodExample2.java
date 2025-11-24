package otherFeatures;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

public class DependsOnMultipleTestMethodExample2 {

	@Test(dependsOnMethods = "myTestC")
	public void myTestA() {
		System.out.println("I am in myTestA");
	}

	@Test
	public void myTestB() {
		System.out.println("I am in myTestB");
	}

	@Test(dependsOnMethods = "myTestA")
	public void myTestC() {
		System.out.println("I am in myTestC");
	}	
}
