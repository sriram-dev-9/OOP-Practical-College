
// Q17
class Animal {
    String name;
    public Animal(String name) {
        this.name = name;
    }
    void eat() {
        System.out.println(name + " is eating.");
    }
}
class Lion extends Animal {
    public Lion(String name) {
        super(name);
    }
    void roar() {
        System.out.println(name + " is roaring loudly!");
    }
}
public class Q17 {
    public static void main(String[] args) {
        Animal genericAnimal = new Animal("Generic Animal");
        genericAnimal.eat();
        Lion simba = new Lion("Simba");
        simba.eat(); 
        simba.roar(); 
    }
}

