package mock_live_coding_practice.gpt.tamagotchi_care_system;

public class Main {
    /*
    Requirements:
- Manage three types of pets: Cat, Dog, Dragon.
- Each pet has a name.
- Feed all pets.
- Put all pets to sleep.
- Each pet implements its own behavior.
- Manage pets without knowing their concrete types.

    Entities their state and behavior:
    * CareSystem: void feedAll(); void sleepAll(); void addPet(Pet pet); List<Pet> pets;
    * abstract Pet: String name; abstract eat(); abstract sleep();
    * Cat extends Pet(name): @override eat() "ест рыб"; @Override sleep() "спит на подоконнике";
    * Dog extends Pet(name): @override eat() "ест мясо"; @Override sleep() "спит в будке";
    * Dragon extends Pet(name): @override eat() "ест уголь"; @Override sleep() "спит в пещере";

     Relationships:
     CareSystem has a pet and   Cat,Dog,Dragon is a Pet

     Design:
     final private name; getName();
     private final List<Pet> pets = ArrayList<>;
     addPet(null)- > IllegalArgumentException,
     Pet(name.isBlank()) || Pet(name == null) -> IllegalArgumentException,
     */

    public static void main(String[] args) {
        CareSystem careSystem = new CareSystem();

        careSystem.feedAll();

        //Happy Path
           careSystem.addPet(new Cat("Tom"));
           careSystem.addPet(new Dog("Rex"));
           careSystem.addPet(new Dragon("Drogo"));
           // Negative Case: Add a null pet
           try{
               careSystem.addPet(null);
           }catch (IllegalArgumentException e) {
               System.out.println(e.getMessage());
           }
           // Negative Case: Empty pet name
           try{
               careSystem.addPet(new Cat(""));
           }catch (IllegalArgumentException e){
               System.out.println(e.getMessage());
           }
           // Negative Case: Null pet name
           try{
               careSystem.addPet(new Cat(null));
           }catch (IllegalArgumentException e){
               System.out.println(e.getMessage());
           }
           // Negative Case: Whitespace-only pet name
           try{
               careSystem.addPet(new Cat("   "));
           }catch (IllegalArgumentException e){
               System.out.println(e.getMessage());
           }
           careSystem.feedAll();
           careSystem.sleepAll();

    }
}
