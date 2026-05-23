package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class test2 
{
	@Test
public void Demo5()
{
	System.out.println("namasteeee");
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
	}
}
