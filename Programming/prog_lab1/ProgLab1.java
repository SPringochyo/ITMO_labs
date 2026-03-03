import java.util.Random;
import java.lang.Math;

public class ProgLab1 {

    public static long[] w = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19};
    public static double[] x = new double[16];
    public static double[][] l = new double[19][16];

    public static void main(String[] args) {
        Random r = new Random();

        for (int i = 0; i < 16; i++) {
            x[i] = (r.nextDouble() * 9) - 6;
        }

        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 16; j++) {
                if (i == 9) {
                    l[i][j] = lElement(i,j);
                    if (l[i][j] > 0) {
                        System.out.printf("%.2e  ", l[i][j]);
                    } else {
                        System.out.printf("%.2e ", l[i][j]);
                    }
                } else {
                    l[i][j] = lElement(i,j);
                    System.out.print(Double.isNaN(l[i][j]) ? l[i][j] + "       " : l[i][j] > 0 ? String.format("%.2f", l[i][j]) + "      " : String.format("%.2f", l[i][j]) + "     ");
                }
            }
            System.out.println();
        }
    }

    public static double lElement(int i, int j) {
        double elem;

        if(w[i] == 10){
            elem = Math.pow(4 * (4 - Math.pow((Math.sin(x[j]) * (Math.PI - Math.pow(x[j], 3))), 2)), 3);
        } else if(w[i] == 1 || w[i] == 3 || w[i] == 4 || w[i] == 6 || w[i] == 11 || w[i] == 14 || w[i] == 15 || w[i] == 17 || w[i] == 18){
            elem = Math.cbrt(Math.sin(x[j]) / 4);
        } else {
            elem = Math.atan(Math.cos(Math.pow((Math.pow(((2/3) * Math.pow(x[j], (x[j] - 0.5)/x[j])), 3) * (0.25 + Math.pow(Math.E, Math.pow((3/4) * x[j], x[j])))), 2)));
        }

        return elem;
    }
}