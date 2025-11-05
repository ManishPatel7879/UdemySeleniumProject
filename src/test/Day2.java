package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Day2 {
	
	
	@Test
	public void Test1() {
		System.out.println("Day2: test1: pass");
	}
	
	
	@Test
	public void test2() {
		System.out.println("Day2: Test2: pass");
	}
	
	
	
	@BeforeTest
	public void BeforeTest() {
		
		
		System.out.println("I will execute first");
	}

}
