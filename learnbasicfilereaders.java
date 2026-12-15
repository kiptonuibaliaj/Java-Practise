public class BasicFileReaders {
    public static void main(String[] args) {
        String filePath = "sample_market_data.csv";
        
        // Create a File object
        File file = new File(filePath);
        
        // Check if the file exists
        System.out.println("File exists: " + file.exists());
        
        // Get the file size in bytes
        System.out.println("Size: " + file.length() + " bytes");
        
        try {
            // Create a Path object from the file path
            Path path = Paths.get(filePath);            
            List<String> lines = Files.readAllLines(path);           
            System.out.println("Total lines: " + lines.size());
            System.out.println("Header: " + lines.get(0));
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}