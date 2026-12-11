package formatter;
import java.util.List;

public class TableOutputFormatter implements OutputFormatter{

    @Override
    public void printToConsole(List<List<String>> data) {
        System.out.println("Printing data in table format.");
    }
}
