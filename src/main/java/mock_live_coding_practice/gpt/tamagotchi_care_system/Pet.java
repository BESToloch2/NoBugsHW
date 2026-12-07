package mock_live_coding_practice.gpt.tamagotchi_care_system;

public abstract class Pet {

    private final String name;

    protected Pet(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name can not be null or empty");
        this.name = name;
    }

    abstract void eat();
    abstract void sleep();

    public String getName(){
        return name;
    }
}
