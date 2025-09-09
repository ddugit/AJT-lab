/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package factory;

/**
 *
 * @author User1
 */
// Windows button
public class WindowsButton implements Button {
    public void paint() {
        System.out.println("Rendering Windows Button");
    }
}

// Mac button
public class MacButton implements Button {
    public void paint() {
        System.out.println("Rendering Mac Button");
    }
}

// Windows checkbox
class WindowsCheckbox implements Checkbox {
    public void paint() {
        System.out.println("Rendering Windows Checkbox");
    }
}

// Mac checkbox
public class MacCheckbox implements Checkbox {
    public void paint() {
        System.out.println("Rendering Mac Checkbox");
    }
}
