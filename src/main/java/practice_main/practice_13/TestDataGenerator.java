package practice_main.practice_13;

import java.lang.reflect.Field;
import java.util.Random;

public class TestDataGenerator {

    public static Object generate(Class<?> clazz) throws Exception {
        Object result = clazz.getConstructor().newInstance();

        Random random = new Random();

        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {
            field.setAccessible(true);

            if (field.isAnnotationPresent(RandomString.class)) {
                RandomString annotationStr = field.getAnnotation(RandomString.class);
                field.set(result, "a".repeat(annotationStr.length()));
            } else if (field.isAnnotationPresent(RandomInt.class)) {
                RandomInt annotationInt = field.getAnnotation(RandomInt.class);
                field.set(result, random.nextInt(annotationInt.min(), annotationInt.max() + 1));
            }
        }

        return result;
    }
}
