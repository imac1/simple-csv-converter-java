package formatter;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TableOutputFormatter implements OutputFormatter{

    @Override
    public void printToConsole(List<List<String>> data) {
        System.out.println("Printing data in table format.");
    }
}
