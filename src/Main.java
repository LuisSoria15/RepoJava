import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Dog myDog = new Dog("Fido");
        Cat myCat = new Cat("Whiskers");
        Human owner = new Human("Alice", Arrays.asList(myDog, myCat));
        myDog.makeSound(); myCat.makeSound();
        owner.describePets();
    }
}