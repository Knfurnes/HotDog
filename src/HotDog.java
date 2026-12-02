public class HotDog {

    public long printMenu() {

        // Store  topping names
        String[] toppings = {"Ketchup", "Mustard", "Chopped Onions",
                "Tomato Wedge", "Sweet Relish",
                "Sport Peppers", "Sauerkraut"};

        // Store topping prices in cents
        int[] prices = {15, 17, 20, 25, 30, 35, 45};

        // Store  number of combinations printed
        long[] count = {0};

        // Print combinations starting at zero toppings
        for (int size = 0; size <= toppings.length; size++) {

            // Print every combination
            printCombinations(toppings, prices, 0, size,
                    "Dog in Bun", 99, count);
        }

        return count[0];
    }


    private void printCombinations(String[] toppings, int[] prices,
                                   int start, int remaining,
                                   String description, int price,
                                   long[] count) {

        // Print hot dog when all toppings are selected
        if (remaining == 0) {

            // Print combination and its price
            System.out.printf("%3d %-75s $%.2f%n",
                    count[0], description, price / 100.0);

            // Increase combination count
            count[0]++;
            return;
        }

        // Teest each available topping
        for (int i = start; i <= toppings.length - remaining; i++) {

            // Create a new hot dog description
            String newDescription = description.equals("Dog in Bun")
                    ? description + " with " + toppings[i]
                    : description + ", " + toppings[i];

            // Continue building  combination
            printCombinations(toppings, prices, i + 1,
                    remaining - 1, newDescription,
                    price + prices[i], count);
        }
    }

    public static void main(String[] args) {

        // Create a HotDog
        HotDog obj = new HotDog();

        // Print the menu
        long count = obj.printMenu();

        // Check that all 128 combinations were printed
        assert count == 128;
    }
}
