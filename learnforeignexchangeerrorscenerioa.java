class Main {
    public static void main(String[] args) {
        launchTestsAndPrint(ExchangeAppTest.class);
    }
}

class ExchangeAppTest {
    @Test
    void convert_throwsException_whenGetRateThrowsException() {
        EuropeanCentralBankServer bank = new EuropeanCentralBankServer();
        ExchangeApp exchangeApp = new ExchangeApp(bank);
        Exception expectedException = null;

        try {
            double result = exchangeApp.convertEuroTo("Invalid Currency", 1000);
        } catch (Exception e) {
        	expectedException = e;
        }
       	// Assert that the exception is an instance of the correct class
        assertInstanceOf(RuntimeException.class, expectedException);
        // Assert that the exception message is correct
        assertEquals("Currency not in ECB list: Invalid Currency", expectedException.getMessage());
    }
}

/*
Exercise
Foreign Exchange: Error scenario
The documentation for the EuropeanCentralBankServer library says that attempting to convert to currencies the bank doesn't offer will result in this exception:

new RuntimeException("Currency not in ECB list: " + currencyName)
Write an integration test that verifies this error scenario.

Instructions
100 XP
Fill in the correct assertion to verify the exception is an instance of RuntimeException.
Use the correct assertion to check equality.

 initial error during attempt run
assertInstanceOf(Class<T>, Object) checks whether an object is an instance of a given class. Its first argument must be a Class, such as RuntimeException.class. In your code, you passed it a String as the first argument, which is why the compiler says String cannot be converted to Class<T#3>.
assertEquals(expected, actual) checks that two values are equal. Comparing RuntimeException.class (a class) with expectedException (an exception object) would never be equal, so even if it compiled, this assertion would fail at runtime.
How do you fix it?

Swap the two assertion methods so each one matches its job. Use assertInstanceOf for the type check and assertEquals for the message comparison:

assertInstanceOf(RuntimeException.class, expectedException);
// Assert that the exception message is correct
assertEquals("Currency not in ECB list: Invalid Currency", expectedException.getMessage());
A handy way to remember it: use assertInstanceOf when you're asking "is this object of this type?", and assertEquals when you're asking "are these two values the same?". Choosing the right assertion for the question you're asking is a key testing skill, and you've already got the structure of the test right.
*/