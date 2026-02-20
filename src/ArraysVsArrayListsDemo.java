import java.util.ArrayList;
import java.util.Arrays;

public class ArraysVsArrayListsDemo {

    public static void main(String[] args) {

        System.out.println("Arrays vs ArrayLists - Baking Demo");
        System.out.println();

        int ovenCounter = 0;

        System.out.println("ARRAYLIST SECTION");
        System.out.println();

        // ArrayList can grow/shrink while the program runs
        ArrayList<String> bakingList = new ArrayList<String>();

        bakingList.add("Sourdough");
        bakingList.add("Focaccia");
        bakingList.add("Pan de Champagne");

        System.out.println("Baking list: " + bakingList);

        // ArrayList uses .size()
        int size = bakingList.size();
        System.out.println("Size right now: " + size);

        // Adding more items does not require making a new ArrayList
        bakingList.add("Sweet Roll");
        bakingList.add("Savory Roll");

        System.out.println("After adding more: " + bakingList);

        // Comparing String values with equals()
        if (bakingList.get(0).equals("Sourdough")) {
            System.out.println("Confirmed first item using equals");
        }

        System.out.print("Looping through list: ");
        for (int i = 0; i < bakingList.size(); i++) {
            System.out.print(bakingList.get(i) + " ");
        }
        System.out.println();
        System.out.println();

        bakingList.remove(1);
        System.out.println("After removing index 1: " + bakingList);

        boolean containsPan = bakingList.contains("Pan de Champagne");
        System.out.println("Still has Pan de Champagne? " + containsPan);

        System.out.println();
        System.out.println("-------------------------------");
        System.out.println();

        System.out.println("ARRAY SECTION");
        System.out.println();

        // Arrays have a fixed size once created
        String[] breads = new String[3];

        breads[0] = "Sourdough";
        breads[1] = "Focaccia";
        breads[2] = "Pan de Champagne";

        // Printing an array directly prints a reference, not the contents
        System.out.println("Array printed directly: " + breads);
        System.out.println("Array printed correctly: " + Arrays.toString(breads));

        // Arrays use .length
        int length = breads.length;
        System.out.println("Array length: " + length);

        breads[2] = "Pan de Champagne (Sweet Version)";
        System.out.println("After changing one item: " + Arrays.toString(breads));

        // To “grow” an array, you create a new one and copy values
        String[] bigger = new String[5];

        bigger[0] = breads[0];
        bigger[1] = breads[1];
        bigger[2] = breads[2];

        bigger[3] = "Chocolate Babka";
        bigger[4] = "Garlic Focaccia";

        System.out.println("New bigger array: " + Arrays.toString(bigger));

        System.out.print("Looping bigger array: ");
        for (int i = 0; i < bigger.length; i++) {
            System.out.print(bigger[i] + " | ");
        }

        System.out.println();
        System.out.println();

        ovenCounter++;
        System.out.println("Oven counter: " + ovenCounter);

        System.out.println();
        System.out.println("Program finished.");
    }
}
