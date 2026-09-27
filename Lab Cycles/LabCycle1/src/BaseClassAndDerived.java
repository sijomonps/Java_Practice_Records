// Date: 07-07-2026

package Other.LabCycle1.src;

class myBase{
    private int i;

    public void setI(int i){
        this.i = i;
    }
    public int getI(){
        return i;
    }
}
class myDerived extends myBase{
    private int j;

    public void setJ(int j){
        this.j = j;
    }
    public int getJ(){
        return j;
    }
}

public class BaseClassAndDerived{
    public static void main(String[] args){
        // Create derived class object
        myDerived obj = new myDerived();

        obj.setI(10);

        // Display value
        System.out.println(obj.getI());
    }
}
