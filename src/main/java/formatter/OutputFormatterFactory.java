package formatter;

import org.springframework.stereotype.Component;

@Component
public class OutputFormatterFactory {

    private final JsonOutputFormatter jsonFormatter;
    private final XmlOutputFormatter xmlFormatter;
    private final TableOutputFormatter tableFormatter;

    public OutputFormatterFactory(
            JsonOutputFormatter jsonFormatter,
            XmlOutputFormatter xmlFormatter,
            TableOutputFormatter tableFormatter
    ) {
        this.jsonFormatter = jsonFormatter;
        this.xmlFormatter = xmlFormatter;
        this.tableFormatter = tableFormatter;
    }

    public OutputFormatter createByFormat(OutputFormat format) {

        return switch (format) {
            case JSON -> jsonFormatter;
            case XML -> xmlFormatter;
            case TABLE -> tableFormatter;
        };
    }
}