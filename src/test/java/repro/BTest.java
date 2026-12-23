package repro;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BTest extends BaseB {
    @BeforeClass
    public void setUp() {
        System.out.println("BTest.setUp");
    }

    @Test
    public void b1() {
        System.out.println("BTest.b1");
    }

    @Test
    public void b2() {
        System.out.println("BTest.b2");
    }
}
