public class ImageProcessor {
    public static void main(String[] args) {
        List<Image> images = generateImages(500);
        List<Image> result = images
            // Use a parallel stream for multi-thread processing
            .parallelStream()
            // Apply filters to each image using `map()`
            .map(image -> applyFilters(image)) 
            // Collect images to a single list
            .collect(Collectors.toList()); 
    }

    static Image applyFilters(Image image) {
        image = blur(image);
        image = sharpen(image);
        return image;
    }

    static Image blur(Image image) {
        process(); return new Image(image.id, image.width, image.height);
    }