public class UserDisplay {
    public static void main(String[] args) {
        List<String> usernames = new ArrayList<>();
        usernames.add("Alice123");
        usernames.add("BobTheCoder");
        usernames.add("CharlieDev");
        usernames.add("David99");

        // Convert list to Stream
        Stream<String> stream = usernames.stream();
        // Print each username
        stream.forEach(name -> System.out.println("User: " + name));
    }
}
/*Two concepts are involved here:

Converting a collection to a stream: The List interface provides a method that returns a Stream of its elements, which lets you process the data with the Streams API.
Consuming each element: The Stream interface has a terminal operation that takes a lambda (a Consumer) and runs it once for every element in the stream. Your name -> System.out.println("User: " + name) is exactly the kind of lambda it expects.
*/