package test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class test3 
{

	@BeforeMethod
	public void beforeEveryMethod()
	{
		System.out.println("Executed before every method in test3 class");
	}
	
	@AfterMethod
	public void afterEveryMethod()
	{
		System.out.println("Executed after every method in test3 class");
	}
	@Parameters({"venkatesh"})
	@Test
	public void MobileLoginCarLoan(String coachname)
	{
		System.out.println("Mobile login Car");
		System.out.println(coachname);
	}
	
	@Test(groups= {"groupdemo"})
	public void WebLoginCarLoan()
	{
		System.out.println("Web login Car");
	}

	@AfterSuite
	public void afterSuiteMethod()
	{
		System.out.println("THis is executed at last of whole execution - first from last");
	}
	
	@Parameters({"carLoan","APIKey"})
	@Test
	public void APILoginCarLoan(String carloan,String key)
	{
		System.out.println("API login Car");
		System.out.println(carloan);
		System.out.println(key);
	}


}
