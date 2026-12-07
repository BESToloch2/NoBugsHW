package mock_live_coding_practice.gpt.tamagotchi_care_system;

public class Cat extends Pet{

    public Cat(String name){
        super(name);
    }
    @Override
    public void eat() {
        System.out.println(getName() + " eats fish");
    }

    @Override
    public void sleep() {
        System.out.println(getName() + " sleeps on the windowsill");
    }
}
