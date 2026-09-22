public class Main {
    public static void main(String[] args) {
        long[] e = {5L, 6L, 7L, 8L, 9L, 10L, 11L, 12L, 13L, 14L, 15L, 16L, 17L, 18L};
        double[] x = new double[11];
        for (int i = 0; i < x.length; i++) {
            x[i] = -15.0 + Math.random() * 22.0;
        }
        double[][] b = new double[14][11];
        for (int i = 0; i < e.length; i++) {
            for (int j = 0; j < x.length; j++) {
                if (e[i] == 16) {
                    b[i][j] = Math.cbrt(Math.pow(Math.pow(x[j], (x[j]-1)/x[j]), (1/2 - Math.sin(x[j]))/Math.pow((x[j]+3)/x[j], 3)));
                } else if (e[i] == 6 ||
                    e[i] == 7 ||
                    e[i] == 9 ||
                    e[i] == 11 ||
                    e[i] == 13 ||
                    e[i] == 14 ||
                    e[i] == 18) 
                {
                        b[i][j] = Math.pow((0.5 * (Math.tan(Math.atan((x[j] - 4)/22))-1/3)), 2);
                } else {
                    b[i][j] = Math.cos(Math.cbrt(Math.tan(Math.exp(x[j]))));
                }
            }
        }
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b[i].length; j++) {
                System.out.printf("%.4f\t", b[i][j]); 
            }
            System.out.println();
        }
    }
}