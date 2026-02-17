public class AntiPatterns {
    static class GodObject {
        void doEverything() {
        }
    }
//У коді такі вкладеності стають нечитабельними. Код важко розширювати, не зламавши існуючі гілки.
    static void spaghetti(boolean flag, boolean otherFlag) {
        if (flag) {
            if (otherFlag) {
                System.out.println("A");
            } else {
                System.out.println("B");
            }
        } else {
            System.out.println("C");
        }
    }
//Метод робить кілька справ одночасно: рахує суму чисел, потім рахує суму квадратів, а потім виводить результат. Кожна логічна частина має бути винесена в окремий приватний метод.
    static void longMethod() {
        int sum = 0;
        for (int i = 0; i < 100; i++) {
            sum += i;
        }
        for (int i = 0; i < 100; i++) {
            sum += i * i;
        }
        System.out.println(sum);
    }
//Ми використовуємо звичайний String для складних даних. email — має містити ''@'' має відповідати формату. Краще створити окремі класи.
    static class User {
        String email;
        String phone;
    }
}

