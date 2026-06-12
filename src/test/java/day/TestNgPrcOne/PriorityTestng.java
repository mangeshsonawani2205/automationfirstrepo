package day.TestNgPrcOne;

import org.testng.annotations.Test;

public class PriorityTestng {
	//lecture 50 30min.
  @Test(priority=1, enabled=true,description="used already have valid test data for login", timeOut=2000,invocationCount=3)
  public void testLoginOrangeHrm() throws InterruptedException {
	  System.out.println("hello login");
	  Thread.sleep(1000);
  }
  
  @Test(priority=2,enabled=true,invocationCount=2)
  public void testPIMCreationOrangeHrm() {
	  System.out.println("hello PIMCreation");
	  int num=10/0;
  }
  
  @Test(priority=3,enabled=true, expectedExceptions=ArithmeticException.class)
  public void testPIMUpdateOrangeHrm(){
	  System.out.println("hello PIMUpdate");
	  int num=10/0;
  }
  
  @Test(priority=3,enabled=true,dependsOnMethods="testPIMUpdateOrangeHrm", expectedExceptions=ArithmeticException.class)
  public void testPIMUpdateOrangeHrmOne(){
	  System.out.println("hello PIMUpdate");
	  int num=10/0;
  }
}
