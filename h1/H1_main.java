package h1;

public class H1_main {

    public static void main(String[] args) {
    	
        int zone = 68;
        double price;

        switch (zone) {
            case 1:
                price = 2.00;
                break;
            case 2:
                price = 2.00 + 0.35;
                break;
            case 3:
            case 4:
                price = 2.00 + 0.85;
                break;
            case 5:
                price = 2.00 + 1.55;
                break;
            default:
                price = 4.00;
                break;
        }
        System.out.printf("Für %d Zonen beträgt der Fahrpreis: %.2f €%n", zone, price);
    }
}
