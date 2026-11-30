// Import HashSet
import java.util.HashSet;

public class Sizes {

	public static void main(String[] args) {
    	// Create a HashSet of Integer using parameterized constructor
        HashSet<Integer> heights = new HashSet<Integer>();
		heights.add(72);
        // Add 64 to the set
        heights.add(64);
		heights.add(66);
		heights.remove(64);
        // Add null to the set
        heights.add(null);
		System.out.println(heights);
	}
}
/*
The error comes from the following part of the code:

HashSet<Integer> heights = new HashSet<heights>();
What is the issue?

You're very close, and the overall structure of your code is right. The problem is inside the angle brackets on the right side of the assignment.

The angle brackets (<>) in a generic class like HashSet hold a type parameter, which tells Java what kind of data the collection will store. That type needs to be an actual class name, such as Integer, String, or Double.

In your code, you wrote heights inside the brackets. But heights is the name of your variable, not a type. When the compiler looks for a class called heights, it can't find one, which is why you see the "cannot find symbol" message. Your left side, HashSet<Integer>, is already correct. The right side just needs to use the same type so the two match.

How do you fix it?

Replace heights inside the angle brackets with Integer, so the constructor uses the same type you declared:

HashSet<Integer> heights = new HashSet<Integer>();
Everything else in your code can stay exactly as it is. Once the type matches on both sides, the compiler will know what kind of values your set holds, and your add, remove, and null operations should work as intended. Nice work getting the rest of the logic in place
*/