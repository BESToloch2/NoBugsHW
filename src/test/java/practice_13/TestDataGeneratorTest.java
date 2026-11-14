package practice_13;

import practice_main.practice_13.TestDataGenerator;
import practice_main.practice_13.UserRequest;

public class TestDataGeneratorTest {
    public static void main(String[] args) throws Exception {
        Object result = TestDataGenerator.generate(UserRequest.class);

        System.out.println(result);
    }
}
