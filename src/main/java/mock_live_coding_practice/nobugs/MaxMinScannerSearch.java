package mock_live_coding_practice.nobugs;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class MaxMinScannerSearch {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new User("Iren", "Karpenter"));
        users.add(new User("Pavel", "Morozov"));
        System.out.println(advancedFindMaxUser(users));

        users.add(new User("Zaur", "Mambayev"));
        users.add(new User("Xander", "Dragov"));
        System.out.println(findMaxUser(users));
    }

    public static User advancedFindMaxUser(List<User> users){
        return users.stream().max(Comparator.comparing(User::getFirstName)).orElse(null);
    }

    public static User findMaxUser(List<User> users){
        User maxUser= users.get(0);
        for (User user : users){
            int result = user.compareTo(maxUser);
            if (result == 1) maxUser = user;
        }
      return maxUser;
    }

}

class User implements Comparable<User>{
    private String firstName;
    private String lastName;

    public User(String lastName, String firstName) {
        this.lastName = lastName;
        this.firstName = firstName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(firstName, user.firstName) && Objects.equals(getLastName(), user.lastName);
    }

    @Override
    public int hashCode() {
        Objects.hash(firstName, lastName);
        return 0;
    }

    @Override
    public String toString() {
        return "User{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }

    @Override
    public int compareTo(User o) {
        String fullName = getFirstName() + getLastName();
        return (fullName.compareTo(new String(o.getFirstName() + o.getLastName())));
    }
}