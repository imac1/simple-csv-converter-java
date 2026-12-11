import java.nio.file.Path;

public class SimpleCsvConverter {


    public void convert(Path file) {
         convert(file, OutputFormat.TABLE);
     }


    public void convert (Path file, OutputFormat outputFormat ) {
        System.out.println("I convert CSV to output format");
    }
}
