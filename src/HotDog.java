public class HotDog {

    public long printMenu() {

        // Store topping names
        String[] toppings = {"Ketchup", "Mustard", "Chopped Onions",
                "Tomato Wedge", "Sweet Relish",
                "Sport Peppers", "Sauerkraut"};

        // Store topping prices in cents
        int[] prices = {15, 17, 20, 25, 30, 35, 45};
        // Start  combination count
        long count = 0;

        // cycle through all 128 combinations
        for (int i = 0; i < 128; i++) {
            // Start (the base price)
            int totalPrice = 99;
            // Start hot dog description
            String description = "Dog in Bun";
            // Check toppings
            for (int j = 0; j < 7; j++) {

                // Check if topping is included
                if ((i & (1 << j)) != 0) {
                    // Add  topping name + price
                    description += (description.equals("Dog in Bun")
                            ? " with " : ", ") + toppings[j];
                    totalPrice += prices[j];
                }
            }

            // Show  hot dog + its price
            System.out.printf("%3d %-75s $%.2f%n",
                    count, description, totalPrice / 100.0);

            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        HotDog obj = new HotDog();
        long count = obj.printMenu();
        assert count == 128;
    }
}
