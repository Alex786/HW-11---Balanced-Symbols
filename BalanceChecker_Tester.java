
import java.util.ArrayList;

/**
 * Tester for Homework 11
 * 
 * @author Dr. Lillis
 */
public class BalanceChecker_Tester {
    /**
     * Number of tests run.
     */
    private static int testCount = 0;

    /**
     * Number of errors found.
     */
    private static int errorCount = 0;

    /**
     * Main method to test balanced symbols assignment.
     * 
     * @param args Arguments passed to this program.
     */
    public static void main(String[] args) {
        runTests_A();
        runTests_B();
        runTests_C();

        System.out.println(testCount + " tests run");

        if (errorCount == 0) {
            System.out.println("No Errors Found");
        } else {
            System.out.println(errorCount + " Error(s) Found");
        }

    }

    /**
     * Test strings with typical pairs (), {}, &lt;&gt;, [].
     */
    private static void runTests_A() {
        // Strings are balanced with typical pairs (), {}, <>, and []
        ArrayList<String> balanced = getBalancedStrings();
        BalanceChecker balCheck = new BalanceChecker();
        balCheck.addPair('(', ')');
        balCheck.addPair('{', '}');
        balCheck.addPair('<', '>');
        balCheck.addPair('[', ']');

        for (String s : balanced) {
            testCount++;
            if (!balCheck.isBalanced(s)) {
                errorCount++;
                System.out.println("A1: String: " + s);
                System.out.println("   Is balanced. Reported as unbalanced.");
            }
        }

        ArrayList<String> unBalanced = getUnbalancedStrings();
        for (String s : unBalanced) {
            testCount++;
            if (balCheck.isBalanced(s)) {
                errorCount++;
                System.out.println("A2: String: " + s);
                System.out.println("   Is unbalanced. Reported as balanced.");
            }
        }
    }

    /**
     * Test with no pairs added.
     */
    private static void runTests_B() {
        // All should be balanced since no pairs are added
        BalanceChecker balCheck = new BalanceChecker();

        ArrayList<String> balanced = getBalancedStrings();
        for (String s : balanced) {
            testCount++;
            if (!balCheck.isBalanced(s)) {
                errorCount++;
                System.out.println("B1: String: " + s);
                System.out.println("   Is balanced. Reported as unbalanced.");
            }
        }

        ArrayList<String> unBalanced = getUnbalancedStrings();

        for (String s : unBalanced) {
            testCount++;
            if (!balCheck.isBalanced(s)) {
                errorCount++;
                System.out.println("B2: String: " + s);
                System.out.println("   Is balanced. Reported as unbalanced.");
            }
        }
    }

    /**
     * Test with strange pairs (#,$) and (a,A)
     */
    private static void runTests_C() {
        // Strings are balanced with the pairs (#,$), and (a,A)
        BalanceChecker balCheck = new BalanceChecker();
        balCheck.addPair('#', '$');
        balCheck.addPair('a', 'A');

        ArrayList<String> strangeBalanced = getStrangeBalancedStrings();

        for (String s : strangeBalanced) {
            testCount++;
            if (!balCheck.isBalanced(s)) {
                errorCount++;
                System.out.println("C1: String: " + s);
                System.out.println("   Is balanced. Reported as unbalanced.");
            }
        }

        ArrayList<String> strangeUnbalanced = getStrangeUnbalancedStrings();
        for (String s : strangeUnbalanced) {
            testCount++;
            if (balCheck.isBalanced(s)) {
                errorCount++;
                System.out.println("C2: String: " + s);
                System.out.println("   Is unbalanced. Reported as balanced.");
            }
        }
    }

    /**
     * Return strings that are balanced for test A.
     * 
     * @return Balanced strings for test A
     */
    private static ArrayList<String> getBalancedStrings() {
        ArrayList<String> list = new ArrayList<>();
        list.add("((()))");
        list.add("{{{}}}");
        list.add("<<<>>>");
        list.add("[[[]]]");
        list.add("St. Ambrose");
        list.add("(St.) {A<m[bro]s>e}");

        return list;
    }

    /**
     * Return strings that are unbalanced for test A.
     * 
     * @return Unbalanced strings for test A
     */
    private static ArrayList<String> getUnbalancedStrings() {
        ArrayList<String> list = new ArrayList<>();
        list.add("(()))");
        list.add("{{{}}");
        list.add(">>><<<");
        list.add("]]");
        list.add("]St.[ Ambrose");
        list.add("{St.) {A<m[bro]s>e}");
        list.add("(St.) {A<mbro]s>e}");
        list.add("(St.) {A<m[bros>e}");
        list.add("(St.) {A<m[bro]s>e");
        list.add("{]");

        return list;
    }

    /**
     * Return strings that are balanced for test C.
     * 
     * @return Balanced strings for test C
     */
    private static ArrayList<String> getStrangeBalancedStrings() {
        // These are balanced with the pairs (#,$), and (a,A)
        ArrayList<String> list = new ArrayList<>();
        list.add("##school$$");
        list.add("#$#$#$");
        list.add("Saint Ambrose");
        list.add("(()))");
        list.add("{{{}}");
        list.add(">>><<<");
        list.add("]]");

        return list;
    }

    /**
     * Return strings that are unbalanced for test C.
     * 
     * @return Unbalanced strings for test C
     */
    private static ArrayList<String> getStrangeUnbalancedStrings() {
        // These are unbalanced with the pairs (#,$), and (a,A)
        ArrayList<String> list = new ArrayList<>();
        list.add("#school$$");
        list.add("#$##$");
        list.add("SAINT AMBROSE");
        list.add("(((#)))");
        list.add("$26.50");
        list.add("You're # 1!");

        return list;
    }

}
