public class Lab {
    public static void main(String[] args) {
        long[] e = {5L, 6L, 7L, 8L, 9L, 10L, 11L, 12L, 13L, 14L, 15L, 16L, 17L, 18L};
        double[] x = new double[11];
        for (int i = 0; i < x.length; i++) {
            x[i] = -15.0 + Math.random() * 22.0;
        }
        double[][] b = new double[14][11];
        for (int i = 0; i < 14; i++){
            for (int j = 0; j < 11; j++){
                b[i][j] = calc(e[i], x[j]);
            }
        }
        printmatrix(b);
    }
    public static double calc(long ei, double xj) {
        if (ei == 16) {
            return Math.cbrt(Math.pow(Math.pow(xj, (xj-1)/xj), (1/2 - Math.sin(xj))/Math.pow((xj+3)/xj, 3)));
        } else if (ei == 6 ||
            ei == 7 ||
            ei == 9 ||
            ei == 11 ||
            ei == 13 ||
            ei == 14 ||
            ei == 18) 
        {
            return Math.pow((0.5 * (Math.tan(Math.atan((xj - 4)/22))-1/3)), 2);
        } else {
            return Math.cos(Math.cbrt(Math.tan(Math.exp(xj))));
        }
    }
    public static void printmatrix(double[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%.4f\t", matrix[i][j]); 
            }
            System.out.println();
        }
    }
}