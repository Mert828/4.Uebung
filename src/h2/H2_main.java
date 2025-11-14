package h2;

public class H2_main {

    public static void main(String[] args) {

        boolean x, y, a, b, c;
        int input = 10;

        // x setzen
        switch (input) {
            case 10:
            case 11: x = true; break;
            default: x = false; break;
        }

        // y setzen
        switch (input) {
            case 1:
            case 11: y = true; break;
            default: y = false; break;
        }

        // Eigenschaften
        boolean E1 = x;
        boolean E2 = y;
        boolean E3 = (x != y);

        // a, b, c berechnen
        a = (E1 && E2);
        b = (E1 || E3);
        c = !y;

        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
    }
}
