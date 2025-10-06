import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class BigRectLister {

    public static void main(String[] args) {
        // Build test data (x,y don't matter for perimeter; width & height do)
        List<Rectangle> rects = new ArrayList<>();
        rects.add(new Rectangle(0, 0, 1, 1));   // perimeter = 4
        rects.add(new Rectangle(0, 0, 2, 3));   // perimeter = 10
        rects.add(new Rectangle(0, 0, 3, 3));   // perimeter = 12
        rects.add(new Rectangle(0, 0, 4, 1));   // perimeter = 10
        rects.add(new Rectangle(0, 0, 4, 2));   // perimeter = 12
        rects.add(new Rectangle(0, 0, 5, 2));   // perimeter = 14
        rects.add(new Rectangle(0, 0, 2, 2));   // perimeter = 8
        rects.add(new Rectangle(0, 0, 6, 0));   // perimeter = 12 (height 0 is allowed)
        rects.add(new Rectangle(0, 0, 1, 5));   // perimeter = 12
        rects.add(new Rectangle(0, 0, 10, 1));  // perimeter = 22

        Filter bigFilter = new BigRectangleFilter();

        System.out.println("=== All rectangles (w x h) with perimeter ===");
        for (Rectangle r : rects) {
            double perim = 2 * (r.getWidth() + r.getHeight());
            System.out.printf("Rect (%d x %d) -> perimeter %.1f%n", r.width, r.height, perim);
        }

        System.out.println("\n=== Rectangles with perimeter > 10 ===");
        int count = 0;
        for (Rectangle r : rects) {
            if (bigFilter.accept(r)) {
                double perim = 2 * (r.getWidth() + r.getHeight());
                System.out.printf("BIG: (%d x %d) -> perimeter %.1f%n", r.width, r.height, perim);
                count++;
            }
        }
        System.out.println("\nTotal big rectangles: " + count);
        System.out.println("Done.");
    }
}
