package Classworks;

public class Sqrt {
    public static void main(String[] args) {

        double number = 18.0;
        double guess = number * 0.5;   // Начальное приближение


        for (int i = 0; i < 10; i++) {
            guess = 0.5 * (guess + number / guess);  //рекуррентная формула (метод Ньютона)
        }

        System.out.println("Корень из " + number + " примерно равен: " + guess);
    }
}

