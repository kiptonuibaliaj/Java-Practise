public class LastDigitWithTests {
    public static void main(String[] args) {
        launchTestsAndPrint(LastDigitTest.class);
    }
}

class LastDigitTest {
	// Use the correct annotation to mark this as a JUnit test
    @Test 
    void testLastDigit() {
        int number = 2025;
        // What is the expected output?
        int expected = 5;

        int actual = LastDigit.lastDigit(number);

        // Use the correct JUnit assertion for the scenario
       assertEquals(expected, actual);
    }
}

/*

Digits of a number
Consider the last digit of a number method that we encountered in the previous lesson. This method uses % 10 to grab the last digit of an integer.

Write a PASSING test that illustrates that this method works for a given integer value.

The necessary JUnit packages have been imported for you.

Instructions
Enter the correct annotation that will enable JUnit to execute this test.
Enter the expected last digit of the provided integer.
Use the correct JUnit assertion to assert equality between the expected and actual values.

The annotation: JUnit's annotation for marking a test method is named @Test, not @Junit. Since no class called Junit exists, Java can't find it. You already import org.junit.jupiter.api.Test, so that's the name to use.

The expected value: expected is declared as an int, but 202.5 is a decimal (double). Java won't silently drop the decimal part, so it reports a "lossy conversion." Also, think about what a % 10 does: the remainder operator gives what's left after dividing by 10, which is the last digit of the number. That will always be a whole number between 0 and 9.

The blank assertion: ____ is a placeholder, not a real method. JUnit provides assertion methods (already available through your Assertions.* import) that compare an expected value with an actual one.
*/