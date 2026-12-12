package converter;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;


@Configuration
@ComponentScan(basePackages = {"converter", "formatter"})
public class AppConfig {


    public FileReader fileReader() {
        return new FileReader();
    }


    public SimpleCsvConverter simpleCsvConverter(
            FileReader fileReader,
            formatter.OutputFormatterFactory factory) {

        return new SimpleCsvConverter(fileReader, factory);
    }
}