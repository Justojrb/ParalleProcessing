package recursivealgorithms;

public class RecursiveDivision {

    static String[] products = new String[1000];

    static final int MAX_SIZE = 100;

    public static void main(String[] args) {
        for (int i = 0; i < products.length; i++) {
            products[i] = "Producto " + i;
        }

        recursiveDivision(products, 0, products.length);
    }

    private static void recursiveDivision(String[] products, int left, int right) {
        if (right - left <= MAX_SIZE) {
            System.out.println("Subconjunto final: " + left + " - " + right + " (tamaño " + (right - left) + ")");
            return;
        }

        System.out.println("Dividiendo el rango: " + left + " - " + right);

        int middle = (left + right) / 2;

        recursiveDivision(products, left, middle);
        recursiveDivision(products, middle, right);
    }
}