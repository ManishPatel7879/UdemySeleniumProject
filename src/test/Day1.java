package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class Day1 {
	
	@AfterTest
	public void AfterTest() {
		
		System.out.println("I will execute last");
	}
	
	
	
	@Test
	public void test1() {
		System.out.println("Day1: test1: pass");
	}
	
	
	@Test
	public void test2() {
		System.out.println("Day1: Test2: pass");
	}
	
	
	@Test
	public void Ram() {
		System.out.println("Ram");
	}

}
