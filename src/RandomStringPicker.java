import java.util.Random;

public class RandomStringPicker {
    // Массив из трёх строк
    private String[] strings = {
            "Первая случайная строка",
            "Вторая случайная строка",
            "Третья случайная строка"
    };

    // Объект для генерации случайных чисел
    private Random random = new Random();

    // Метод для генерации случайного числа от 0 до 2
    public int generateRandomIndex() {
        return random.nextInt(3); // 0, 1 или 2
    }

    // Метод который случайным образом выводит одну из трёх строк
    public void printRandomString() {
        int randomIndex = generateRandomIndex();
        System.out.println(strings[randomIndex]);
    }
}
