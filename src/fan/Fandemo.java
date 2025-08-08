package fan;

import java.util.ArrayList;
import java.util.Scanner;
//import java.util.Scanner;

public class Fandemo {
    public static void main(String[] args) {
        ArrayList<Fan> fanArrayList = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        // Create 100 fans and add them to the ArrayList
        for (int i = 0; i < 100; i++) {
            fanArrayList.add(new Fan());
        }


   //     Scanner sc = new Scanner(System.in);

        boolean outerrunning = true;


        while (outerrunning) {
            System.out.println("Enter the fan number to test (0-99) or -1 to exit:");
            int fanNumber = sc.nextInt();

            if (fanNumber == -1) {
                outerrunning = false;
                continue;
            }

            if (fanNumber < 0 || fanNumber >= fanArrayList.size()) {
                System.out.println("Invalid fan number! Please enter between 0-99");
                continue;
            }

            Fan f = fanArrayList.get(fanNumber);
            boolean running = true;
            while (running) {

                System.out.println("---- Fan controls---");
                System.out.println(" 1. switch on the fan ");
                System.out.println(" 2. switch off the fan ");
                System.out.println("3. increase speed of the fan");
                System.out.println("4. decrease speed of the fan");
                System.out.println("5. Press any key to continue");
                int choice = sc.nextInt();
                //1,2,3,4,5
                switch (choice) {
                    case 1: {
                        System.out.println("starting the fan");
                        if (f.switchOn() == false) {
                            f.switchOn();
                        } else {
                            System.out.println("fan is already on");
                        }
                        break;
                    }
                    case 2: {
                        f.switchOff();
                        //System.out.println("turning off the fan");
                        break;

                    }
                    case 3: {
                        f.increaseSpeed();
                        System.out.println("increase speed of the fan");
                        break;
                    }
                    case 4: {
                        f.decreaseSpeed();
                        System.out.println("decrease speed of the fan");
                        break;
                    }
                    case 5: {
                        running = false;
                        System.out.println("select another fan");
                        break;
                    }
                }
            }


        }
    }
}