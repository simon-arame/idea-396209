package repro;

import org.testng.annotations.BeforeSuite;

public abstract class BaseA {
    @BeforeSuite
    public void initA() {
        System.out.println("BaseA.initA on " + getClass().getSimpleName());
    }
}
