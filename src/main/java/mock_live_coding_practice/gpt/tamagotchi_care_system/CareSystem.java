package mock_live_coding_practice.gpt.tamagotchi_care_system;

import java.util.ArrayList;
import java.util.List;

public class CareSystem {
    private final List<Pet> pets;

    public CareSystem(){
        pets = new ArrayList<>();
    }
    public void addPet(Pet pet){
        if (pet == null) throw new IllegalArgumentException("Pet can not be null");
        pets.add(pet);
    }

    public void feedAll(){
        for(Pet pet : pets){
            pet.eat();
        }
    }
    public void sleepAll(){
        for(Pet pet : pets){
            pet.sleep();
        }
    }


}
