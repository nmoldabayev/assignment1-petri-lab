public class PetriTests {
    public static void main(String[] args) {
        int passed = 0;
        int failed = 0;

        // test 1: invalid microbe constructor values
        Microbe m1 = new Microbe("", null, 150, 0.1);
        if (m1.getName().equals("microbe") && m1.getSpecies().equals("unknown")
                && m1.getEnergy() == 50 && m1.getSize() == 1.0) {
            System.out.println("Test 1 passed");
            passed++;
        } else {
            System.out.println("Test 1 failed");
            failed++;
        }

        // test 2: second constructor defaults
        Microbe m2 = new Microbe("Test", "E. coli");
        if (m2.getEnergy() == 50 && m2.getSize() == 1.0 && m2.getGeneration() == 1 && m2.isAlive()) {
            System.out.println("Test 2 passed");
            passed++;
        } else {
            System.out.println("Test 2 failed");
            failed++;
        }

        // test 3: eat max 100
        m2.eat(80);
        if (m2.getEnergy() == 100) {
            System.out.println("Test 3 passed");
            passed++;
        } else {
            System.out.println("Test 3 failed");
            failed++;
        }

        // test 4: microbe dies when energy reaches 0
        Microbe m3 = new Microbe("Weak", "Coccus", 5, 2.0);
        m3.live();
        if (m3.getEnergy() == 0 && !m3.isAlive()) {
            System.out.println("Test 4 passed");
            passed++;
        } else {
            System.out.println("Test 4 failed");
            failed++;
        }

        // test 5: dead microbe cannot eat
        if (!m3.eat(20) && m3.getEnergy() == 0) {
            System.out.println("Test 5 passed");
            passed++;
        } else {
            System.out.println("Test 5 failed");
            failed++;
        }

        // test 6: division creates generation 2 and splits energy
        Microbe parent = new Microbe("Alpha", "Bacillus", 90, 1.5);
        Microbe child = parent.divide();
        if (child != null && child.getName().equals("Alpha-g2") && child.getGeneration() == 2
                && parent.getEnergy() == 45 && child.getEnergy() == 45) {
            System.out.println("Test 6 passed");
            passed++;
        } else {
            System.out.println("Test 6 failed");
            failed++;
        }

        // test 7: invalid dish constructor values
        PetriDish badDish = new PetriDish("   ", 200);
        if (badDish.getLabel().equals("dish") && badDish.getCapacity() == 10) {
            System.out.println("Test 7 passed");
            passed++;
        } else {
            System.out.println("Test 7 failed");
            failed++;
        }

        // test 8: add capacity limit and null check
        PetriDish small = new PetriDish("Small", 2);
        boolean ok1 = small.add(new Microbe("A", "Sp"));
        boolean ok2 = small.add(new Microbe("B", "Sp"));
        boolean ok3 = small.add(new Microbe("C", "Sp"));
        boolean okNull = small.add(null);
        if (ok1 && ok2 && !ok3 && !okNull && small.getCount() == 2) {
            System.out.println("Test 8 passed");
            passed++;
        } else {
            System.out.println("Test 8 failed");
            failed++;
        }

        // test 9: get with wrong index
        if (small.get(-1) == null && small.get(2) == null && small.get(0) != null) {
            System.out.println("Test 9 passed");
            passed++;
        } else {
            System.out.println("Test 9 failed");
            failed++;
        }

        // test 10: alive count, strongest and average energy
        PetriDish lab = new PetriDish("Lab", 5);
        Microbe low = new Microbe("Low", "Sp", 30, 1.0);
        Microbe high = new Microbe("High", "Sp", 70, 1.0);
        Microbe dead = new Microbe("Dead", "Sp", 2, 1.0);
        dead.live();
        lab.add(dead);
        lab.add(low);
        lab.add(high);
        if (lab.countAlive() == 2 && lab.strongest() == high && lab.averageEnergy() == 50.0) {
            System.out.println("Test 10 passed");
            passed++;
        } else {
            System.out.println("Test 10 failed");
            failed++;
        }

        // test 11: removeDead shifts elements
        int removed = lab.removeDead();
        if (removed == 1 && lab.getCount() == 2 && lab.get(0) == low && lab.get(1) == high) {
            System.out.println("Test 11 passed");
            passed++;
        } else {
            System.out.println("Test 11 failed");
            failed++;
        }

        // test 12: tick adds daughter without running live() on her
        PetriDish sim = new PetriDish("Sim", 5);
        sim.add(new Microbe("Mother", "Sp", 90, 1.0));
        int born = sim.tick();
        if (born == 1 && sim.getCount() == 2 && sim.get(1).getEnergy() == 43) {
            System.out.println("Test 12 passed");
            passed++;
        } else {
            System.out.println("Test 12 failed");
            failed++;
        }

        System.out.println();
        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}