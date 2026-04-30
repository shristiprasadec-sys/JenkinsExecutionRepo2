package Demo_Jenkins;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo_JenkinsTest {

	@Test
	public void Demo_JenkinsTest() {
		
		Reporter.log(">>>>>>>******Hi From Jenkins******<<<<<<<<" , true);
		Reporter.log(">>>>>>>******Hi From Jenkins2******<<<<<<<<" , true);
		
	}
}
