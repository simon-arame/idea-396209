package repro;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ATest extends BaseA {
    @BeforeClass
    public void setUp() {
        System.out.println("ATest.setUp");
    }

    @Test
    public void a1() {
        System.out.println("ATest.a1");
    }

    @Test
    public void a2() {
        System.out.println("ATest.a2");
    }
}
