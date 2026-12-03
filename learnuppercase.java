public class CityProcessor {
    public static void main(String[] args) {
        List<String> cities = List.of("paris", "london", "new york", "paris");

        Set<String> uniqueUppercaseCities = cities.stream()
        	// Convert each city name to uppercase
            .map(city -> city.toUpperCase())
            // Collect the result and store in a Set
            .collect(Collectors.toSet());

        System.out.println(uniqueUppercaseCities);
    }
}