import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Bean;

@Configuration
@ComponentScan("formatter")
public class AppConfig {

    @Bean
    public FileReader fileReader() {
        return new FileReader();
    }

    @Bean
    public SimpleCsvConverter simpleCsvConverter(
            FileReader fileReader,
            formatter.OutputFormatterFactory factory) {

        return new SimpleCsvConverter(fileReader, factory);
    }
}