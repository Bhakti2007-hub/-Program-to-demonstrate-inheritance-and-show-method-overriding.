interface Father 
{
    public void father1();
} 

interface Mother 
{
    public void mother1();
}

class Child implements Father, Mother
{
    public void father1() {
        System.out.println("IN FATHER INTERFACE");
    }
    public void mother1() {
        System.out.println("IN MOTHER INTERFACE");
    }
    public void child111() {
        System.out.println("IN CHILD CLASS");
    }
}

class Child1 extends Child {
    public void beta() {
        System.out.println("IN CHILD1");
    }
} 

class Child2 extends Child {
    public void theta() {
        System.out.println("IN CHILD2");
    }
} 

public class Hybrid {
    public static void main(String args[]) {
        Child c = new Child();
        Child1 c1 = new Child1();
        Child2 c2 = new Child2();

        // Using Child
        c.father1();
        c.mother1();
        c.child111();

        // Using Child1
        c1.father1();
        c1.mother1();
        c1.child111();
        c1.beta();

        // Using Child2
        c2.father1();
        c2.mother1();
        c2.child111();
        c2.theta();
    }
}
