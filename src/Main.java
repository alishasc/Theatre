// show menu for rest of program

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // arrays of seat rows
        int[][] seatRows = {
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 }
        };

        // welcome and menu
        System.out.println(
                        "Welcome to the New Theatre\n" +
                "------------------------------------------------\n" +
                        "Please select an option:\n" +
                        "1) Buy a ticket\n" +
                        "2) Print seating area\n" +
                        "3) Cancel ticket\n" +
                        "4) List available seats\n" +
                        "5) Save to file\n" +
                        "6) Load from file\n" +
                        "7) Print ticket information and total price\n" +
                        "8) Sort tickets by price\n" +
                        "0) Quit\n" +
                "------------------------------------------------"
        );

        int selectedOption = scanner.nextInt();
        switch (selectedOption) {
            case 1:
                // buy ticket
                break;
            case 2:
                // print seating area
                break;
            case 3:
                // cancel ticket
                break;
            case 4:
                // list available seats
                break;
            case 5:
                // save data
                break;
            case 6:
                // load data
                break;
            case 7:
                // print ticket info and total price
                break;
            case 8:
                // sort tickets by price
                break;
            case 0:
                // quit
                break;



            // loop each array in seatRows
//        for (int i = 0 ; i < seatRows.length; i++) {
//            System.out.println("row: " + seatRows[i].length);
//
//            // loop each element within the inner array
//            for (int j = 0; j < seatRows[i].length; j++) {
//                System.out.print(seatRows[i][j] + " ");
//            }
//            System.out.println();
//        }
        }
    }
}









