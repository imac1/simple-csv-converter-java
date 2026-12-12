import formatter.OutputFormat;
import formatter.OutputFormatter;
import formatter.OutputFormatterFactory;

import java.nio.file.Path;
import java.util.List;

public class SimpleCsvConverter {

    private final FileReader fileReader = new FileReader();
    private final OutputFormatterFactory formatterFactory = new OutputFormatterFactory();

    public void convert(Path file) {
         convert(file, OutputFormat.TABLE);
     }


    public void convert (Path file, OutputFormat outputFormat ) {
        List<List<String>> data =  fileReader.readData(file);
        OutputFormatter formatter =
                formatterFactory.createByFormat(outputFormat);

        formatter.printToConsole(data);
    }



}
