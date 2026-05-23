package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class test2 
{
	@Test
public void Demo5()
{
	System.out.println("namasteeee");
	System.out.println("welcome to the git practice session");
	System.out.println("This is second developer project");
}
	@Test
	public void Demo8()
	{
		System.out.println("namasteeee");
		System.out.println("welcome to the git practice session");
		System.out.println("This is second developer project");
	}
	
	@AfterTest      //This is will be executed with last priority inside the module/folder where it is defined
	public void LastPriority()
	{
		System.out.println("Last statement is printed here");
	}
	@Test(groups= {"groupdemo"})
	public void Demo6()
	{
		System.out.println("Tataaaaa");
		System.out.println("Changes made by gitspace git");
		System.out.println("changes the code");
		System.out.println("developer 3 made these modifications");
		
		
	}
}
