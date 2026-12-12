package formatter;


public class OutputFormatterFactory {

    public OutputFormatter createByFormat(OutputFormat outputFormat) {

        return switch (outputFormat) {
            case JSON -> new JsonOutputFormatter();
            case XML -> new XmlOutputFormatter();
            case TABLE -> new TableOutputFormatter();
        };
    }
}