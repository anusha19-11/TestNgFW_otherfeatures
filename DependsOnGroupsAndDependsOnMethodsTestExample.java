package otherFeatures;

import org.testng.annotations.Test;

public class DependsOnGroupsAndDependsOnMethodsTestExample {

	@Test(dependsOnGroups = "Group1")
	public void myTestA() {
		System.out.println("I am in myTestA");
		
	}

	@Test(groups = "Group1")
	public void myTestB() {
		System.out.println("I am in myTestB");
		
	}

	@Test(groups = "Group1", dependsOnMethods = "myTestD")
	public void myTestC() {
		System.out.println("I am in myTestC");
	}
	
	@Test(groups = "Group1")
	public void myTestD() {
		System.out.println("I am in myTestD");
	}
}
