package app;

import app.domain.Normalizer;
import app.domain.SortedLetters;
import app.io.ConsoleWriter;
import app.io.FileReader;
import app.utils.AnagramGrouper;

import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: java app.Main <sample file>");
            System.exit(1);
        }

        var reader = new FileReader();
        var words = reader.readFile(Path.of(args[0]));

        var grouper = new AnagramGrouper(Normalizer.DEFAULT, new SortedLetters());
        var groups = grouper.group(words);

        new ConsoleWriter().writeGroups(groups);

    }
}
