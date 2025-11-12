package Interview;

class Animal{

    public void sound(){
        System.out.println("Sound from Animal class.");
    }

    public void walk(){
        System.out.println("Walk from Animal class.");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Sound from Dog class.");
    }

    public void fetch(){
        System.out.println("Fetch from Dog class.");
    }

}

public class Polymorphism {

    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.sound();

        if (dog instanceof Dog){
            ((Dog) dog).fetch();
        }


    }

}
