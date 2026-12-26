package Classworks;

public class Exponenta {
    public static void main(String[] args) {
        double some_x = -1;
        double acc = 1;


        int fac = 1;

        int i = 1;

        double last_cur = (some_x) / (fac);
        acc += last_cur;
        i++;


        while (true) {
            double cur = last_cur * (some_x / i);

            if ((cur > (double) 0.00001) | cur <  (double) -0.00001){
                acc += cur;
                i++;
                last_cur = cur;
            } else break;
        }
        System.out.println(acc);
    }
}
