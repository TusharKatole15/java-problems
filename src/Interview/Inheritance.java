package Interview;



interface interfaceA{
    public void methodA();

    public void methodB();
}

class Parent{

    public void sound(){
        System.out.println("Sound from Parent class.");
    }
}
class Child extends Parent implements interfaceA{

    @Override
    public void methodA() {
        System.out.println("MethodA");
    }

    @Override
    public void methodB() {
        System.out.println("MethodB");
    }
}

public class Inheritance {

    public static void main(String[] args) {

        Child child = new Child();
        child.sound();
        child.methodA();
        child.methodB();

        interfaceA obj = child;
        obj.methodA();

    }

}
