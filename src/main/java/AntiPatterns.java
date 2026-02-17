public class AntiPatterns {
    static class GodObject {
        void doEverything() {
        } // God Object
    }

    static void spaghetti(boolean flag, boolean otherFlag) {
        if (flag) {
            if (otherFlag) {
                System.out.println("A");
            } else {
                System.out.println("B");
            }
        } else {
            System.out.println("C");
        } // Spaghetti Code
    }

    static void longMethod() {
        int sum = 0;
        for (int i = 0; i < 100; i++) {
            sum += i;
        }
        for (int i = 0; i < 100; i++) {
            sum += i * i;
        }
        System.out.println(sum);
    } // Long method

    static class User {
        String email;
        String phone;
    } // Primitive Obsession
}