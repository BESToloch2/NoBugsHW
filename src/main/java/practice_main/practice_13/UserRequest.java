package practice_main.practice_13;

public class UserRequest {
    @RandomString(length = 8)
    private String username;

    @RandomString(length = 12)
    private String password;

    @RandomInt(min = 18, max = 80)
    private int age;

    @Override
    public String toString() {
        return "UserRequest{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", age=" + age +
                '}';
    }
}
