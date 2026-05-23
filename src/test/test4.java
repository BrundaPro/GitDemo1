package test;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class test4 
{
	
	@Test(dataProvider="getData")
	public void MobileLoginHomeLoan(String username,String password)
	{
		System.out.println("Mobile login Home");
		System.out.println(username);
		System.out.println(password);
	}
	
	
	@Test(groups= {"groupdemo"})
	public void WebLoginHomeLoan()
	{
		System.out.println("Web login Home");
	}

	@Test(dependsOnMethods={"MobileLoginHomeLoan"})
	public void APILoginHomeLoan()
	{
		System.out.println("API login Home");
	}
	
	@DataProvider
	public Object[][] getData()
	{
		Object[][] userData=new Object[3][2]; //3- number of rows 2-number of columns, this is mulit-dimension object array
		//number of rows decides how many times data set to be run
		
		// 1st data Set
		userData[0][0]="Firstusername";
		userData[0][1]="Firstpassword";
		
		//2nd data set
		userData[1][0]="Secondusername";
		userData[1][1]="Secondpassword";
		
		//3rd data set
		userData[2][0]="Thirdusername";
		userData[2][1]="Thirdpassword";
		
		return userData;
	}


}
