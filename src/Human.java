import java.util.List;
public class Human {
    private String name;
    private List<Object> pets;

    public Human(String name, List<Object> pets) {
        this.name = name; this.pets = pets;
    }
    public void describePets() {
        System.out.println(name + "'s pets:");
        for (Object pet : pets) {
            String type = pet.getClass().getSimpleName();
            System.out.println("- Type: " + type + ".");
        }
    }
}