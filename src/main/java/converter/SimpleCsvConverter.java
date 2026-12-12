package converter;

import formatter.OutputFormat;
import formatter.OutputFormatter;
import formatter.OutputFormatterFactory;
import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.util.List;

@Component
public class SimpleCsvConverter {

    private final FileReader fileReader;
    private final OutputFormatterFactory formatterFactory;

    public SimpleCsvConverter (FileReader fileReader,
         OutputFormatterFactory formatterFactory) {
     this.fileReader = fileReader;
     this.formatterFactory = formatterFactory;
 }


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
