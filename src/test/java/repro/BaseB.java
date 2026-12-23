package repro;

import org.testng.annotations.BeforeSuite;

public abstract class BaseB {
    @BeforeSuite
    public void initB() {
        System.out.println("BaseB.initB on " + getClass().getSimpleName());
    }
}
