public class PetriTests {
    private static int passes = 0;
    private static int fails = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passes++;
            System.out.println("PASS  "+name);
        } else {
            fails++;
            System.out.println("FAIL  "+name);
        }
    }

    public static void main(String[] args) {
        Microbe m1 = new Microbe("Bob", "Debuggus", 90, 1.5);
        check("Constructor running normally sets acceptable fields",
                m1.getName().equals("Bob") && m1.getSpecies().equals("Debuggus")
                        && m1.getEnergy() == 90 && m1.getSize() == 1.5
                        && m1.getGeneration() == 1 && m1.isAlive());

        check("Metabolism rounds upwards)", m1.metabolism() == 5);

        Microbe daughter = m1.divide();
        check("Division splits energy and creates daughter of correct generation",
                daughter != null && m1.getEnergy() == 45 && daughter.getEnergy() == 45
                        && daughter.getName().equals("Bob-g2") && daughter.getGeneration() == 2);

        PetriDish dish = new PetriDish("Lab1", 5);
        dish.add(m1);
        dish.add(daughter);
        check("Dish tracks stats (count, alive, strongest)",
                dish.getCount() == 2 && dish.countAlive() == 2 && dish.strongest() == m1);
        Microbe zeroEnergy = new Microbe("Zero", "Debuggus", 0, 0.5);
        check("Boundary energy 0 and size 0.5 accepted and alive (initially)",
                zeroEnergy.getEnergy() == 0 && zeroEnergy.getSize() == 0.5 && zeroEnergy.isAlive());

        zeroEnergy.live();
        check("Energy 0 microbe dies immediately (first \"live()\"))",
                !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        Microbe capTest = new Microbe("Max", "Debuggus", 80, 10.0);
        check("Boundary energy 80 canDivide() is true because of \">=\"", capTest.canDivide());
        capTest.eat(50);
        check("Energy caps at 100", capTest.getEnergy() == 100);

        Microbe oddDivide = new Microbe("Odd", "Debuggus", 81, 1.0);
        Microbe oddDaughter = oddDivide.divide();
        check("Odd energy 81 divides into 40 and 40",
                oddDivide.getEnergy() == 40 && oddDaughter != null && oddDaughter.getEnergy() == 40);






        Microbe bad = new Microbe("   ", null, -10, Double.NaN);
        check("Invalid stat inputs make for a default microbe state",
                bad.getName().equals("microbe") && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50 && bad.getSize() == 1.0);

        check("setName rejects \"\"",
                !bad.setName("") && bad.getName().equals("microbe"));

        check("setSize accepts only in-range values",
                !bad.setSize(Double.NaN) && !bad.setSize(10.1) && bad.getSize() == 1.0);

        check("eat() does not overflow if food is in negatives",
                !bad.eat(-5) && bad.eat(Integer.MAX_VALUE) && bad.getEnergy() == 100);

        PetriDish invalidDish = new PetriDish("", 0);
        check("Invalid dish defaults to name of \"dish\" and size of 10",
                invalidDish.getLabel().equals("dish") && invalidDish.getCapacity() == 10);

        PetriDish compactDish = new PetriDish("Compact", 3);
        Microbe aliveA = new Microbe("A", "S1", 50, 1.0);
        Microbe dyingB = new Microbe("B", "S1", 1, 1.0);
        Microbe aliveC = new Microbe("C", "S1", 60, 1.0);
        compactDish.add(aliveA);
        compactDish.add(dyingB);
        compactDish.add(aliveC);
        compactDish.tick(); // dyingB dies
        int removed = compactDish.removeDead();
        check("removeDead gaps are none",
                removed == 1 && compactDish.getCount() == 2
                        && compactDish.get(0) == aliveA && compactDish.get(1) == aliveC
                        && compactDish.get(2) == null);

        System.out.println("\nPASS: " + passes + ", FAIL: " + fails);
    }
}