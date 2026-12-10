import java.util.Scanner;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CW2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a Card (e.g 1S is an Ace of Spades): ");
        String card1 = scanner.nextLine().trim().toUpperCase();
        System.out.println("You entered: " + card1);

        System.out.print("Enter another Card (e.g 1S is an Ace of Spades): ");
        String card2 = scanner.nextLine().trim().toUpperCase();
        System.out.println("You entered: " + card2);

        System.out.println(cardCompare(card1, card2));
        
        System.out.print("Enter a Card to search for in the file: ");
        String searchCard = scanner.nextLine().trim().toUpperCase();

        System.out.print("Enter the file name to search in: ");
        String fileName = scanner.nextLine().trim();

        try {
            System.out.println(binarySearch(fileName, searchCard));
        } catch (IOException e) {
            System.out.println("Could not read file: " + fileName);
        }
        scanner.close();


    }

    static int cardValue(String card) {
        // Implement the logic to get the value of a card
        String rank = card.substring(0, card.length() - 1); // Get the rank of the card

        switch (rank){

            case "J":
                return 11;
            case "Q":
                return 12;
            case "K":
                return 13;
            case "A":
                return 14;
        }
        return Integer.parseInt(rank); // Return the numeric value for numbered cards
    }

    static int cardCompare (String card1, String card2) {
        //Flipping the string so that the suit is at the front
        String suit1 = new StringBuilder(card1).reverse().toString();
        String suit2 = new StringBuilder(card2).reverse().toString();


        int suitValue1 = 0;
        int suitValue2 = 0;

        // Assigning values to the suits
        if (suit1.charAt(0) == 'H') {
            suitValue1 = 1;
        }
        if (suit1.charAt(0) == 'C') {
            suitValue1 = 2;
        }
        if (suit1.charAt(0) == 'D') {
            suitValue1 = 3;
        }
        if (suit1.charAt(0) == 'S') {
            suitValue1 = 4;
        }

        if (suit2.charAt(0) == 'H') {
            suitValue2 = 1;
        }
        if (suit2.charAt(0) == 'C') {
            suitValue2 = 2;
        }
        if (suit2.charAt(0) == 'D') {
            suitValue2 = 3;
        }
        if (suit2.charAt(0) == 'S') {
            suitValue2 = 4;
        }

        // Returning a value based on the compared suits
        if (suitValue1 < suitValue2) {
            return -1;
        }
        if (suitValue1 > suitValue2) {
            return 1;
        }
       


        // Implement the logic to compare two cards
        int value1 = cardValue(card1);
        int value2 = cardValue(card2);
        // Return -1 if card1 is less than card2
        if (value1 < value2) {
            return -1;

        }
        // Return 0 if they are equal
        if (value1 == value2) {
            return 0;
        }
        // Return 1 if card1 is greater than card2
        if (value1 > value2) {
            return 1;
        }
        return 0; // Placeholder return value
    }

    static int binarySearch(String fileName, String card) throws IOException {

        List<String> cardsList = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        String line;

        while ((line = reader.readLine()) != null) {
            cardsList.add(line.trim());
        }
        //Condition and loop fo rthe search
        int lowerLimit = 0;
        int upperLimit = cardsList.size() - 1;

        while (lowerLimit <= upperLimit) {
            int mid = lowerLimit + (upperLimit - lowerLimit) / 2;
            String midCard = cardsList.get(mid);

            int comparisonResult = cardCompare(card, midCard);

            // Card found at index mid
            if (comparisonResult == 0) {
                reader.close();
                return mid; 

                // Search in the left half
            } else if (comparisonResult < 0) {
                upperLimit = mid - 1;

                // Search in the right half
            } else {
                lowerLimit = mid + 1;
            }
        }
        //Card not found, so return -1
        reader.close();
        return -1; 
    } 
}