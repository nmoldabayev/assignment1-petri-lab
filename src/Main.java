public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish 1", 10);

        dish.add(new Microbe("Alpha", "E. coli", 85, 1.5));
        dish.add(new Microbe("Beta", "Bacillus", 50, 1.2));
        dish.add(new Microbe("Gamma", "Coccus", 8, 0.9));
        dish.add(new Microbe("Delta", "Spirillum", 40, 1.8));

        System.out.println("Start:");
        dish.printReport();

        for (int i = 1; i <= 6; i++) {
            int born = dish.tick();
            System.out.println();
            System.out.println("Tick " + i + ", new microbes: " + born);
            System.out.println(dish);

            if (i == 3) {
                dish.feedAll(10);
                System.out.println("Fed all (+10): " + dish);
            }
        }

        System.out.println();
        Microbe max = dish.strongest();
        if (max != null) {
            System.out.println("Strongest: " + max);
        } else {
            System.out.println("No alive microbes");
        }

        int removed = dish.removeDead();
        System.out.println("Removed dead: " + removed);

        System.out.println();
        System.out.println("Final:");
        dish.printReport();
    }
}