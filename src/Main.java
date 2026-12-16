public class Main {
    public static void main(String[] args) {

        Microbe invalid = new Microbe("", "Debuggus", 500, -3.0);
        System.out.println("Invalid input microbe turned into " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Tima", "Sixsevenus", 67, 0.567));
        dish.add(new Microbe("Java", "Javacoccus", 85, 1.2));
        dish.add(new Microbe("Smol", "Sizeuss", 60, 0.5));
        dish.add(new Microbe("TheHarderTheyFall", "Sizeuss", 70, 10.0));
        dish.add(new Microbe("Duracell", "Javacoccus", 101, 1.5));
        dish.add(invalid);

        System.out.println("Initial state:");
        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 20; t++) {
            if (t <= 3) {
                System.out.println(">> Feeding dish (+25 food)");
                dish.feedAll(25);
            } else {
                System.out.println(">> No food added");
            }

            int born = dish.tick();
            System.out.println(">> Daughters born this tick: " + born);

            dish.printReport();

            if (t%2 == 0 && t != 16 && t != 14 ) {
                int cleaned = dish.removeDead();
                System.out.println(">> Tick " + t + " cleanup - Removed dead microbes: " + cleaned);
            }

            System.out.println();
        }
        System.out.println("Final:");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}