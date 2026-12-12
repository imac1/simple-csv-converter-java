package converter;

import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.util.List;
@Component
public class FileReader {

    public List<List<String>> readData (Path file) {
        System.out.println("read data response");
       return null;
    }
}
