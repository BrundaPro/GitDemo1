package test;

import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class test1 {
	@Test
	public void Demo1() {
		System.out.println("Hellooo");
	}
	
	@BeforeSuite
	public void beforeSuiteMethod()
	{
		System.out.println("This is executed at No 1 position before anything started");
	}

	@Test
	public void Demo2() {
		System.out.println("Byeeee");
		Assert.assertTrue(false);
	}
	@Test
	public void Demo9() {
		System.out.println("Byeeee");
		Assert.assertTrue(false);
	}
	
	@Test
	public void AnotherDemo3() {
		System.out.println("Come on lets run");
	}
	
	@Test(groups= {"groupdemo"})
	public void Demo4() {
		System.out.println("Lets Eat");
	}
	
	@BeforeTest     //This will be executed with priority inside the module/folder where it is defined
	public void firstPriority()
	{
		System.out.println("This block is executed first");
	}
}
