package pgm1;
import org.testng.Assert;
import org.testng.annotations.Test;

public class testResult {
@Test
public void testPass() {
	Assert.assertEquals(Result.display(55),"Pass");	
}
@Test
public void testFail() {
	Assert.assertEquals(Result.display(10),"Fail");	
}
@Test
public void testInvalid() {
	Assert.assertEquals(Result.display(-22),"Invalid");	
}
}
