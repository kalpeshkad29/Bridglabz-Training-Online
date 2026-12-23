public class quadratic_equation {
    public static void main(String[] args) {
        double a = 1, b = -5, c = 6;
        double D = b * b - 4 * a * c;
        if (D > 0) {
            double root1 = (-b + Math.sqrt(D)) / (2 * a);
            double root2 = (-b - Math.sqrt(D)) / (2 * a);

            System.out.println( D);
            System.out.println( root1);
            System.out.println(root2);
        }
        else if (D == 0) {
            double root = -b / (2 * a);

            System.out.print( D);
            System.out.print( root);
        }
        else {
            System.out.print(D);
        }
    }
}
