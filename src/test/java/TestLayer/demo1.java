package TestLayer;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


import BaseLayer.Baseclass;
import PageLayer.HomePage;
import PageLayer.LoginPage;
import PageLayer.PimPage;

public class demo1 extends Baseclass {

	@Test(priority=0)
	public void init() {
		Baseclass.initialize();

	}

	@Parameters({"userName","Password"})
	@Test(priority=1)
	public void valiadteLoginpage(String uname,String pass) {

		LoginPage login = new LoginPage();

		login.validateLogin(uname, pass);

	}

	@Test(priority=2)
	public void validateHomePage() {
		HomePage ho = new HomePage();

		ho.validateHomepageTitle();
		ho.validateHomePageLogo();

	}

	@Test(priority=3)
	public void validatePimpage() {

		PimPage p = new PimPage();

		p.addEmplyeeOnPIMpage();
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
}
