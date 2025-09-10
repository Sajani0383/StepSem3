package com.company.extended;
import com.company.security.AccessModifierDemo;
public class ExtendedDemo extends AccessModifierDemo {
    public ExtendedDemo(int privateField, String defaultField, double protectedField, boolean publicField) {
        super(privateField, defaultField, protectedField, publicField);
    }
    public void testInheritedAccess() {
        // System.out.println(privateField);   // not accessible
        // System.out.println(defaultField);   // not accessible
        System.out.println(protectedField);    // accessible (via inheritance)
        System.out.println(publicField);       // accessible
        // privateMethod();   // not accessible
        // defaultMethod();   // not accessible
        protectedMethod();    // accessible
        publicMethod();       // accessible
    }
    @Override
    protected void protectedMethod() {
        System.out.println("Overridden protected method called");
    }
    public static void main(String[] args) {
        AccessModifierDemo parent = new AccessModifierDemo(2, "Parent", 10.1, false);
        ExtendedDemo child = new ExtendedDemo(3, "Child", 15.5, true);
        // Accessible from parent
        System.out.println(parent.publicField);
        parent.publicMethod();
        // Accessible from child
        child.testInheritedAccess();
    }
}
