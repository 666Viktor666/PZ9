public class Main {
    public static void main(String[] args) {
        RandomStringPicker picker = new RandomStringPicker();

        // Выводим несколько случайных строк для демонстрации
        System.out.println("Случайные строки:");
        for (int i = 0; i < 5; i++) {
            picker.printRandomString();
        }
    }
}