public class Lab12 {
    public static void main(String[] args) {

        Bottle b7 = new Bottle(7,0);
        Bottle b10 = new Bottle(10,0);

        System.out.println("Start");
        b7.showInfo();
        b10.showInfo();
        System.out.println();


        System.out.println("Step 1: Fill 10 litre bottle");
        b10.filled();
        b7.showInfo();
        b10.showInfo();
        System.out.println();


        System.out.println("Step 2: Pour from 10L to 7L until full");
        b10.pourUntilFull(b7);
        b7.showInfo();
        b10.showInfo();
        System.out.println();


        System.out.println("Step 3: Empty 7 litre bottle");
        b7.pourAll();
        b7.showInfo();
        b10.showInfo();
        System.out.println();


        System.out.println("Step 4: Pour all from 10L to 7L");
        b10.pourAll(b7);
        b7.showInfo();
        b10.showInfo();
        System.out.println();


        System.out.println("Step 5: Fill 10 litre bottle again");
        b10.filled();
        b7.showInfo();
        b10.showInfo();
        System.out.println();


        System.out.println("Step 6: Pour from 10L to 7L until full");
        b10.pourUntilFull(b7);
        b7.showInfo();
        b10.showInfo();
        System.out.println();

        System.out.println("Result: Bottle 10 litre has 6 litre.");
    }
}