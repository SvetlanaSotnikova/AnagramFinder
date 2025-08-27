package app.io;

import java.util.List;

public class ConsoleWriter {
    public void writeGroups(List<List<String>> groups) {
        for (List<String> group : groups) {
            System.out.println(String.join(" ", group));
        }
    }
}
