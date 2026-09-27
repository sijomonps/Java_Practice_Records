// Date: 07-07-2026

package Other.LabCycle1.src;

class Base {
    int a;
    void show1(){
        a = 1;
        System.out.print("Base Class");
    }
}

class Derived extends Base{
    void show(){
        System.out.println("Derived Class"+a);
    }
}

public class MultiLevelInheritance {
    public static void main(String[] args){
        // Create derived object
        Derived s = new Derived();

        s.show1();
    }
}
