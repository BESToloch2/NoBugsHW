package mock_live_coding_practice.gpt.tamagotchi_care_system;

public abstract class Pet {

    private final String name;

    protected Pet(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Pet name can not be null or empty");
        this.name = name;
    }

   public abstract void eat();
    public abstract void sleep();

    public String getName(){
        return name;
    }
}
