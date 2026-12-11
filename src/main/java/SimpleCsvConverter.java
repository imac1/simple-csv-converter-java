import java.nio.file.Path;

public class SimpleCsvConverter {

    private final FileReader fileReader = new FileReader();

    public void convert(Path file) {
         convert(file, OutputFormat.TABLE);
     }


    public void convert (Path file, OutputFormat outputFormat ) {
        fileReader.readData(file);
        System.out.println("I convert CSV to output format");
    }



}
