package mock_live_coding_practice.gpt.tamagotchi_care_system;

public class Dog extends Pet{
    public Dog(String name){
        super(name);
    }
    @Override
    public void eat() {
        System.out.println(getName() + " eats meat");
    }

    @Override
    public void sleep() {
        System.out.println(getName() + " sleeps in the doghouse");
    }
}
