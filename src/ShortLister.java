import javax.swing.*;
import java.io.*;
import java.util.*;

public class ShortLister {
    public static void main (String[] args) {


        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select a text file with words");
        int result = chooser.showOpenDialog(null);

        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Exiting.");
            return;
        }

        File selectedFile = chooser.getSelectedFile();
        ArrayList<String> words = new ArrayList<>();

        try (Scanner scanner = new Scanner(selectedFile)) {
            while (scanner.hasNext()) {
                words.add(scanner.next());
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }


        ShortWordFilter filter = new ShortWordFilter();
        System.out.println("Short words (length < 5):");
        for (String word : words) {
            if (filter.accept(word)) {
                System.out.println(word);
            }
        }
    }
}

