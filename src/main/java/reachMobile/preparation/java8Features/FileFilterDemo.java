package reachMobile.preparation.java8Features;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class FileFilterDemo {

    public static void main(String[] args) {
        List<File> files = Arrays.asList(
                new File("document.pdf"),
                new File("image.jpg"),
                new File("report.txt"),
                new File("photo.png"),
                new File("data.csv"),
                new File("archive.zip")
        );

        System.out.println("=== File Filter Demo ===\n");

        Predicate<File> isPdf = file -> file.getName().endsWith(".pdf");
        System.out.println("PDF Files:");
        filterFiles(files, isPdf).forEach(System.out::println);

        Predicate<File> isImage = file -> {
            String name = file.getName().toLowerCase();
            return name.endsWith(".jpg") || name.endsWith(".png") || name.endsWith(".gif");
        };
        System.out.println("\nImage Files:");
        filterFiles(files, isImage).forEach(System.out::println);

        Predicate<File> isTextBased = FileFilterDemo::isTextFile;
        System.out.println("\nText-based Files:");
        filterFiles(files, isTextBased).forEach(System.out::println);

        Predicate<File> isImageOrPdf = isImage.or(isPdf);
        System.out.println("\nImage or PDF Files:");
        filterFiles(files, isImageOrPdf).forEach(System.out::println);

        System.out.println("\nNon-image Files:");
        filterFiles(files, isImage.negate()).forEach(System.out::println);
    }

    public static List<File> filterFiles(List<File> files, Predicate<File> predicate) {
        return files.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    private static boolean isTextFile(File file) {
        String name = file.getName().toLowerCase();
        return name.endsWith(".txt") || name.endsWith(".csv") || name.endsWith(".log");
    }
}
