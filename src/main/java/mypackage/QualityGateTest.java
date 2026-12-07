package mypackage;

public class QualityGateTest {

    public void testQuality() {

        int unusedVariable = 100;

        String unusedText = "Quality Gate Testing";

        if (true) {
            System.out.println("Testing quality gate");
        }

        try {
            int result = 10 / 2;
        } catch (Exception e) {
            // Empty catch block
        }
    }

    public void emptyMethod() {
    }

    public void duplicateCondition(int number) {

        if (number > 10) {
            System.out.println("Greater than 10");
        } else if (number > 10) {
            System.out.println("Duplicate condition");
        }
    }
}
