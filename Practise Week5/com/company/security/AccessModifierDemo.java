package com.company.main;
import com.company.security.AccessModifierDemo;
public class PackageTestMain {
    public static void main(String[] args) {
        AccessModifierDemo obj = new AccessModifierDemo(1, "Cross", 5.5, true);
        // System.out.println(obj.privateField);   // not accessible
        // System.out.println(obj.defaultField);   // not accessible
        // System.out.println(obj.protectedField); // not accessible (outside package, not subclass)
        System.out.println(obj.publicField);       // accessible

        // obj.privateMethod();   // not accessible
        // obj.defaultMethod();   // not accessible
        // obj.protectedMethod(); // not accessible
        obj.publicMethod();       // accessible
    }
}
