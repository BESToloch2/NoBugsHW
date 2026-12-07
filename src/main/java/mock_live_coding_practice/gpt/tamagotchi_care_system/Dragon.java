package mock_live_coding_practice.gpt.tamagotchi_care_system;

public class Dragon extends Pet{
    public Dragon(String name) {
        super(name);
    }

    @Override
    public void eat() {
        System.out.println(getName() + " eats coal");
    }

    @Override
    public void sleep() {
        System.out.println(getName() + " sleeps in the cave");
    }
}
