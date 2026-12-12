import formatter.OutputFormat;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;


public class ConverterApplication {



    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("No input file defined");
            return;
        }

        if (args.length > 2) {
            System.err.println("Utilizare: [json|xml|table] <cale.csv>");
            return;
        }

        OutputFormat format = OutputFormat.TABLE;
        if (args.length == 2) {
            try {
                format = OutputFormat.valueOf(args[0].toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException ex) {
                System.err.println("Format necunoscut. Alege json, xml sau table.");
                return;
            }
        }

        Path csvPath;
        try {
            csvPath = Paths.get(args[args.length - 1]);
        } catch (InvalidPathException ex) {
            System.err.println("Calea către fișier este invalidă.");
            return;
        }

        System.out.println("Fișier CSV: " + csvPath);
        System.out.println("Format: " + format);

        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext(
                             "applicationContext.xml")) {

            SimpleCsvConverter csvConverter =
                    context.getBean(
                            "csvConverter",
                            SimpleCsvConverter.class);

            csvConverter.convert(csvPath, format);
        }


    }


}