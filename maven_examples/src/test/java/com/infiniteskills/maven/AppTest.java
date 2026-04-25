package com.infiniteskills.maven;

import junit.framework.Test;
import junit.framework.TestCase;

public class AppTest extends TestCase {

    public AppTest(String testName) {
        super(testName);
    }

    public static Test suite() {
        return new Test(AppTest.class);
    }

    public void testApp() {
        assertTrue(true);
    }

	private void assertTrue(boolean b) {
		// TODO Auto-generated method stub
		
	}
}