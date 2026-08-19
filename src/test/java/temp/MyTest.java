package temp;

import java.lang.reflect.Method;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class MyTest {

    @BeforeMethod
    public void setUp(Method method) {
        if (method.getName().equals("testToSkip")) {
            return;
        }
        System.out.println("Setup running for " + method.getName());
    }

    @AfterMethod
    public void tearDown(Method method) {
        if (method.getName().equals("testToSkip")) {
            return;
        }
        System.out.println("Teardown running for " + method.getName());
    }

    @Test(priority =1)
    public void testToSkip() {
        System.out.println("This test skips setup/teardown");
    }

    @Test(priority =2)
    public void testNormal() {
        System.out.println("This test runs setup/teardown normally");
    }
}