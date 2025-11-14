package h1;

public class H1_main {

    public static void main(String[] args) {

        int zone = 4;
        double price = 0;

        switch (zone) {
            case 1:
                price = 2.00;
                break;

            case 2:
                price = 2.00 + 0.35;
                break;

            case 3:
            case 4:
                price = 2.00 + 0.50;
                break;

            case 5:
                price = 2.00 + 0.70;
                break;

            default:   // ab Zone 6
                price = 4.00;
                break;
        }

        System.out.println("Zone: " + zone);
        System.out.println("Preis: " + price + " €");
    }
}

