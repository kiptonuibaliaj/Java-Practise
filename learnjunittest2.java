public class LastDigitWithTests {
    public static void main(String[] args) {
        launchTestsAndPrint(LastDigitTest.class);
    }
}

class LastDigit {
    public static int lastDigit(int a) {
        return a % 10;
    }
}

class LastDigitTest {
    // Use the correct annotation to mark this as a JUnit test
    @Test
    void testLastDigit() {
        int number = -2025;
        int expected = 5;

        // Call the method under test
        int actual = LastDigit.lastDigit(7);

        // Use the correct JUnit assertion for the scenario
        assertEquals(expected, actual);
    }
}

/*

Digits of a number fail
Now that you've written a successful test, write a test that will fail when it encounters unexpected behavior at an edge case.

Software engineers often intentionally write failing tests to demonstrate the existence of a bug.

The necessary JUnit packages have been imported for you.

Instructions
Enter the correct annotation that will enable JUnit to execute this test.
Call the method under test.
Use the correct JUnit assertion to assert expected behavior - the test fails.


@Test annotation, set up your number and expected values, and you're calling a method on the LastDigit class. The compiler is just confused about which method you want.

When you write LastDigit.something(...), Java looks for a method with that exact name inside the LastDigit class. The only method that class defines is lastDigit. The name testLastDigit is actually the name of your test method inside LastDigitTest, so it doesn't exist in LastDigit. That's why the compiler reports "cannot find symbol."

There's also a small logic mismatch: you set up number as the input for the test, but the call passes 7 instead. Since expected is based on number, the test should use that same variable.

How do you fix it?

Call the method that really exists in LastDigit, and pass in your number variable:
*/