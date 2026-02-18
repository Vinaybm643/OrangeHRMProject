package StepDefinition;

import JavaUtils.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	TestContext testcontext;

	public Hooks(TestContext context) {
		this.testcontext = context;
	}

	@Before
	public void setUp() {
		testcontext.initialize();
	}
/*
	@After
	public void tearDown() {
		testcontext.driverf.quitDriver();
	}
*/
}
