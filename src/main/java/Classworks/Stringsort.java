package Classworks;

public class Stringsort {
    public static int[] memory;

    public static void main(String[] args) {
        //арифметическая последовательность
        int count = 4;  //сколько элементов хотим сложить
        int start = 2;  //с какого элемента стартуем
        int step = 5;  //шаг прогрессии
        // 2 7 12 17
        int sum = arifmPosled(start, step, count);
        System.out.println(sum);


        //геометрическая последовательность
        int count2 = 4;  //сколько элементов хотим сложить
        int start2 = 2;  //с какого элемента стартуем
        int step2 = 2;  //шаг прогрессии
        // 2 4 8 16 (2^n, n >= 0)
        int sum2 = geomPosled(start2, step2, count2);
        System.out.println(sum2);



        //Вычислить 10 элемент T(n) = 3T(n-1) - 5T(n-2), T(0) = 0, T(1) = 1
        int n = 10;
        memory = new int[n + 1];  //мемоизация
        System.out.println(T(n));
    }




    public static int arifmPosled(int current, int step, int count) {
        if (count == 0)
            return 0;

        return current + arifmPosled(current + step, step, count - 1);
    }

    public static int geomPosled(int current, int step, int count) {
        if (count == 0)
            return 0;

        return current + geomPosled(current * step, step, count - 1);
    }

    public static int T(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;

        if (memory[n] != 0) {
            return memory[n];
        }

        memory[n] = 3 * T(n - 1) - 5 * T(n - 2);
        return memory[n]; // сделать мемоизацию
    }






}
