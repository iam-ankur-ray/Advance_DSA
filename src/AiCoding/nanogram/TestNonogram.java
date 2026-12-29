package AiCoding;

public class TestNonogram {
    public static void main(String[] args) {
        testLineValidation();
        testPossibilitiesWithGaps();
        System.out.println("All tests passed!");
    }

    public static void testLineValidation() {
        // [1, 0, 1] with clue [1, 1] should be valid (two groups of 1)
        assert Grid.isLineValid(new int[] { 1, 0, 1 }, new int[] { 1, 1 })
                : "1,0,1 with clue 1,1 should be valid";
        // [1, 1, 0] with clue [2] should be valid (one group of 2)
        assert Grid.isLineValid(new int[] { 1, 1, 0 }, new int[] { 2 })
                : "1,1,0 with clue 2 should be valid";
        // [1, 0, 1] with clue [2] should be invalid
        assert !Grid.isLineValid(new int[] { 1, 0, 1 }, new int[] { 2 })
                : "1,0,1 with clue 2 should be invalid";
        // [0, 0, 0] with clue [0] should be valid (empty line)
        assert Grid.isLineValid(new int[] { 0, 0, 0 }, new int[] { 0 })
                : "0,0,0 with clue 0 should be valid";
        System.out.println("PASS: testLineValidation");
    }

    public static void testPossibilitiesWithGaps() {
        // clue [1, 1] in length 3: only valid option is [1, 0, 1]
        java.util.List<int[]> poss = Solver.generatePossibilities(3, new int[] { 1, 1 });
        assert poss.size() == 1
                : "length 3, clue [1,1] should have 1 possibility, got " + poss.size();
        assert java.util.Arrays.equals(poss.get(0), new int[] { 1, 0, 1 })
                : "should be [1,0,1]";

        // clue [1, 1] in length 4: [1,0,1,0], [1,0,0,1], [0,1,0,1]
        poss = Solver.generatePossibilities(4, new int[] { 1, 1 });
        assert poss.size() == 3
                : "length 4, clue [1,1] should have 3 possibilities, got " + poss.size();
        // All possibilities must have a gap between the two 1-groups
        for (int[] p : poss) {
            java.util.List<Integer> groups = new java.util.ArrayList<>();
            int count = 0;
            for (int cell : p) {
                if (cell == 1) {
                    count++;
                } else {
                    if (count > 0)
                        groups.add(count);
                    count = 0;
                }
            }
            if (count > 0)
                groups.add(count);
            assert groups.size() == 2 && groups.get(0) == 1 && groups.get(1) == 1
                    : "each possibility should have groups [1, 1]";
        }
        System.out.println("PASS: testPossibilitiesWithGaps");
    }

}
