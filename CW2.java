import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class CW2 {
    public static void main(String[] args) {
        // Inputs and outputs for cardCompare
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a Card (e.g 1S is an Ace of Spades): ");
        String card1 = scanner.nextLine().trim().toUpperCase();
        System.out.println("You entered: " + card1);

        System.out.print("Enter another Card (e.g 1S is an Ace of Spades): ");
        String card2 = scanner.nextLine().trim().toUpperCase();
        System.out.println("You entered: " + card2);

        System.out.println(cardCompare(card1, card2));
        
        //Inputs and Outputs for binarySearch
        System.out.print("Enter a Card to search for in the file: ");
        String searchCard = scanner.nextLine().trim().toUpperCase();

        System.out.print("Enter the file name to search in: ");
        String fileName = scanner.nextLine().trim();

        try {
            System.out.println(binarySearch(fileName, searchCard));
        } catch (IOException e) {
            System.out.println("Could not read file: " + fileName);
        }

        //Inputs and Outputs for mergeSort
       System.out.print("Enter the file name to sort: ");
        String storeCardsFileName = scanner.nextLine().trim();

        for (String card : bubbleSort(storeCardsFileName)) {
            System.out.println(card);}

        for (String card : mergeSort(storeCardsFileName)) {
            System.out.println(card);}
        
       // try{ArrayList<String> sortedCards = bubbleSort(storeCards(storeCardsFileName));
               // for (String card : sortedCards) {
                   // System.out.println(card);
               // }
           // } catch (IOException e) {
               // System.out.println("Could not read file: " + storeCardsFileName);
           // }

        //try{ArrayList<String> sortedCards = mergeSort(storeCards(storeCardsFileName));
           // for (String card : sortedCards) {
                //System.out.println(card);
           // }
        //} catch (IOException e) {
            //System.out.println("Could not read file: " + storeCardsFileName);
       // }
        
    
        try {
            sortComparison(new String[]{"unsorted10.txt", "unsorted1000.txt", "unsorted10000.txt"});
        } catch (IOException e) {
            System.out.println("Could not read one or more files for comparison.");
        }
        scanner.close();


    }

    static int cardValue(String card) {
        // Implement the logic to get the value of a card
        String rank = card.substring(0, card.length() - 1); 
        
        //Give numeric value to face cards and ace cards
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
        return Integer.parseInt(rank); 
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
        return 0; 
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

            // Card found at middle index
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
    static ArrayList<String> storeCards(String fileName) throws IOException {
        List<String> cardsList = new ArrayList<>();
        // Read the file and store the cards in the list
        Scanner file = new Scanner(new BufferedReader(new FileReader(fileName)));
        while (file.hasNextLine()) {
            String line = file.nextLine().trim();
            if (!line.isEmpty()) {
                cardsList.add(line);
            }
        }
        file.close();
        return (ArrayList<String>) cardsList;
    }

    static ArrayList<String> mergeSorterArrayList(ArrayList<String> cardsList) throws IOException {
        //So the it doesnt error if the list size is 0 or 1, as it is already sorted
        if (cardsList.size() <= 1) {
            return cardsList;
        }
        //Splitting the list into two halves
        int n = cardsList.size();
        int mid = n / 2;
        ArrayList<String> left = new ArrayList<>(cardsList.subList(0, mid));
        ArrayList<String> right = new ArrayList<>(cardsList.subList(mid, n));

        //Recursively sorting the two halves
        left = mergeSorterArrayList(left);
        right = mergeSorterArrayList(right);
        return merge(cardsList, left, right);
    }
    static ArrayList<String> merge(ArrayList<String> cardList, ArrayList<String> left, ArrayList<String> right) {
        int i=0, j=0, k=0;

        int leftSize = left.size();
        int rightSize = right.size();

        //Merging the two halves back together
        while (i < leftSize && j < rightSize) {
            if (cardCompare(left.get(i), right.get(j)) <= 0) {
                cardList.set(k, left.get(i));
                i = i + 1;
            } else {
                cardList.set(k, right.get(j));
                j = j + 1;
            }
            k = k + 1;
        }
        //if there is remainder in either list, add them to end of lmerged list
        while (i < leftSize) {
            cardList.set(k, left.get(i));
            i = i + 1;
            k = k + 1;
        }
        while (j < rightSize) {
            cardList.set(k, right.get(j));
            j = j + 1;
            k = k + 1;
        }
        return cardList;
    }

    static ArrayList<String> bubbleSorterArrayList(ArrayList<String> cardsList) throws IOException {

        int i =0 ;
        int j = 0;
        int n = cardsList.size();

        // Bubble sort algorithm to sort the cards
        while (i < n - 1) {
            j = 0;
            while (j < n - i - 1) {
                if (cardCompare(cardsList.get(j), cardsList.get(j + 1)) > 0) {
                    // Swaps the left adjacent card woth the right adjacent card
                    String temp = cardsList.get(j);
                    cardsList.set(j, cardsList.get(j + 1));
                    cardsList.set(j + 1, temp);
                }
                j++;
            }
            i++;
        }
        return cardsList;
    }  
    public static ArrayList<String> bubbleSort(String fileName)  {
        try {
            ArrayList<String> cardsList = storeCards(fileName);
            return bubbleSorterArrayList(cardsList);
        } catch (IOException e) {
            System.out.println("Could not read file: " + fileName);
            return new ArrayList<>();
        }
    }

    public static ArrayList<String> mergeSort(String fileName) {
        try {
            ArrayList<String> cardsList = storeCards(fileName);
            return mergeSorterArrayList(cardsList);
        } catch (IOException e) {
            System.out.println("Could not read file: " + fileName);
            return new ArrayList<>();
        }
    }
    
    static void sortComparison(String[] fileName) throws IOException{
        PrintWriter writer = new PrintWriter(new FileWriter("sortComparison.csv"));
        

        int[] sizes = new int[fileName.length];
        long[] bubbleTimes = new long[fileName.length];
        long[] mergeTimes = new long[fileName.length];

        for (int i = 0; i < fileName.length; i++) {
            
            List<String> cardsList = storeCards(fileName[i]);
            sizes[i] = cardsList.size();
            

            //Storing a copy of the sorts to time them
            ArrayList<String> bubbleTimer = new ArrayList<>(cardsList);
            ArrayList<String> mergeTimer = new ArrayList<>(cardsList);
            
            long startTime1 = System.nanoTime();
            bubbleSorterArrayList(bubbleTimer);
            bubbleTimes[i] =  (System.nanoTime() - startTime1) / 1_000_000;

            long startTime2 = System.nanoTime();
            mergeSorterArrayList(mergeTimer);
            mergeTimes[i] = (System.nanoTime() - startTime2) / 1_000_000;


        }
        for (int size : sizes ) writer.print(", " + size);
        writer.println();

        writer.print("bubbleSort");
        for(long time : bubbleTimes) writer.print(", " + time);
        writer.println();

        writer.print("mergeSort");
        for(long time : mergeTimes) writer.print(", " + time);
        writer.println();

        writer.close();

    

        
    }
}
