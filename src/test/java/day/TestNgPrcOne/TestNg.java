package day.TestNgPrcOne;

import org.testng.annotations.Test;

public class TestNg {
//lecture 50.
	// i will create the normal java file to testng class.
	@Test
	public void test1() {
		System.out.println("Test ng class by normal java class.");
	}
}

// testng method should public, nonstatic and return type as void.
// Test ng file can have more then one @Test method in such case it will be executed alphabetically.
// tests run count depends on @test method.
// now the actual assert method example at lecture 50 and 38 min.
//also get the assignment on testng at the lecture 50 and 48min.