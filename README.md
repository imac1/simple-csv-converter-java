# Simple CSV Converter

## Story

Your task is to create the application that will convert any CSV file into a desired format and print it to console. It MUST support following output formats: JSON, XML and Table.

Here you can find possible scenarios of running complete application:

```bash
java -jar app.jar

# App should exit and display message "No input file defined"
```


```bash
java -jar app.jar file.csv

# App should display data from given file in table (default output format)
```


```bash
java -jar app.jar json file.csv

# App should display data from given file as JSON
```


```bash
java -jar app.jar xml file.csv

# App should display data from given file as XML
```

As you can see, if only one argument is passed to application then it's a path to CSV file. When there are two (or more arguments) then the first one is an output format, and the second one path to CSV file.
If no format is specified, table is default output format.

**Remember.** Your application should be able to read data from **any** CSV file.


### Baby Steps

You will be guided through development process of this application. You will find instructions and tips about architecture of your app, but your responsibility will be to write an algorithms (for reading and displaying data) and at the end connect it all together using Spring Context component.

Let's start!

## What are you going to learn?

- what is a Spring project
- how to use Spring Context in own projects and how it works
- how to define beans using Spring Context mechanism
- how to define bean injections using Spring Context mechanism
- what is the difference between using @Autowired annotation vs. constructor based injection
- what is Factory Design Pattern, when and how it should be used

## Tasks

1. Create new project based in Maven build tool. GroupId set to `imac`
and artifactId to `scc`.

Initialize GIT repository for newly created project, ignore necessary
files from indexing and create first commit. How would you name it?
    - There is a maven project with groupId set to `imac`, and artifactId to `scc`.
    - There is a commit with meaningful name created after setting maven project. Commit includes .gitignore file, and no unnecessary files.

2. Time to create first class. This will be a class with main method to run
application.

Create a class named `ConverterApplication` with `public static main` method
inside it.
In what package you should create this class?

Maybe next commit? ;)
    - There is `ConverterApplication` with `public static main` in it.

3. In the list of possible scenarios above, the first one scenario explains that
_No input file defined_ message should be displayed when no path to CSV file
is given on program execution and program should exit.

In the `main` method, write a code that will handle this situation. Try to
keep it simple.
    - Program displays a message "No input file defined" if no command line arguments are provided.
    - Program exits after displaying the message.

4. The situation with no CSV file defined is handled, at least it should be ;)
Time to handle execution of the program with one or two arguments, where
only CSV file path is defined or output format with CSV file path - look
on the possible scenarios.

In `main` method, write a code that will handle path to CSV file and output
format if it's given.
How would you store these values if I tell you that **you** **can't store
them as String type**? What types will you use?

**Hint:** output format is a complete set of 3 possible values: JSON,
XML and table. What data structure in Java fits best to represent these
values? I can tell you **it's not** any `List` or `Map`.
    - Program properly recognises provided output formats, and input file path.

5. At this point you should have a main method that handles values given
at program execution. It's time to create part responsible for orchestrating
conversion from CSV to desired output.

Create `SimpleCsvConverter` class with method `void convert`. This method
takes 2 arguments: `file` and `outputFormat`. What's important - when
`outputFormat` argument is not given then table output format should be used
by default. How would you implement that? Don't use `if` nor `switch` structures.

Make `convert` method to print message "I convert CSV to output format"
- at least for now.

PS. Do you remember about atomic commits? :)
    - There is a `SimpleCsvConverter` class with `convert` method

6. Instantiate `SimpleCsvConverter` class in `ConverterApplication` class
and execute `convert` method.

Try to run program, if everything works fine you should see some output
in the console.
    - Your application prints some output to the console after receiving command line arguments.

7. Now, the convert method of `SimpleCsvConverter` class should read somehow
data from CSV file and print them to console. Should `SimpleCsvConverter`
class be responsible for reading data and displaying them to console?
If you think not, you're right. How these responsibilities should be split?

Create a class `FileReader` with `readData(? file)` method. What should
be the type of `file` argument? Using what structure will you return data
from `readData` method?

Don't bother with implementation of `readData` method right now.
You will do it later. Just print to console some text, for now ;)
    - There is a `FileReader` class with `readData` method.

8. Aggregate instance of `FileReader` in `SimpleCsvConverter`. What is a proper way to do it (we are not talking about Dependency Inject and Spring Context yet)?
    - `SimpleCsvConverter` **has** a `FileReader`.

9. This step- is about to create classes responsible for displaying output
to console in a specific format. Any idea how these should be split?

We want to have 3 formats supported - XML, JSON and table. Implementation
of displaying may differ for every format. What's more in future we might
decide to extend converter by another formats. That's why interface
and implementations of it for every format is a good way to do it.

Create `OutputFormatter` interface with definition of method
`void printToConsole(? data)` and 3 classes that implement it:
`JsonOutputFormatter`, `XmlOutputFormatter` and `TableOutputFormatter`.
What should be type of `data` argument of `printToConsole` method?
In what package would you put these classes together with an interface?

Don't bother with implementation of these methods. Just put
`System.out.println` with some message inside them, for now. You will
implement them later ;)
    - There is `OutputFormatter` interface, with `printToConsole` method, and three classes: `JsonOutputFormatter`, `XmlOutputFormatter`, `TableOutputFormatter` implementing it.

10. Now you should use one of the implementation of `OutputFormatter` interface inside `convert` method of `SimpleCsvConverter` class. How would you get the proper one based on defined format? Where would you create an instance of proper `OutputFormatter` implementation? One is for sure - you shouldn't do that in `SimpleCsvConverter` class, it's not responsibility of that class. Any idea?
Factory Design Pattern - the solution that is ;)
So, you need a class that responsibility will be to create proper implementation of `OutputFormatter` based on given format argument.
Create `OutputFormatterFactory` class with one method - `OutputFormatter createByFormat(? outputFormat)`.
What would be the type of `outputFormat` argument of `createByFormat` method? I give you a hint - it should be the same as type of `format` argument you passed to `convert` method of `SimpleCsvConverter` class ;)
    - There is `OutputFormatterFactory` class responsible for getting proper `OutputFormatter` implementation based on the provided format.

11. Aggregate instance of `OutputFormatterFactory` inside of `SimpleCsvConverter`. Use `createByFormat` method in `convert` method.`
    - The `createByFormat` method of `OutputFormatterFactory` class is used in `convert` method of `OutputFormatterFactory` class.

12. Now you should have all components with separated responsibilities that will make your application able to read CSV file and print it to console.
    - Program reads csv file, and prints it to the console in desired format.

13. Until now all relevant instances are aggregated into classes by hand,
but I want you to automate to manage these dependencies. You should use
Spring Context component to do that.

Go back to your code and change it that at the end it should use
Dependency Injection mechanism of Spring Context component. Define all
necessary beans and connect them together. Use XML configuration for that.
    - Program uses Dependency Injection mechanism of Spring Context. Configuration is created in XML file.

14. Do you have working solution that uses Dependency Injection mechanism
of Spring Context component? Great!

Move XML based beans configuration to Annotation based configuration.
    - Program uses annotation based configuration.

15. At this point you should have beans config done by annotation, but your XML
probably still contains some configuration that tells Application Context
that beans config is done by annotation.

Try to avoid using XML configuration at all. How? Use Java based config.
Good luck! :)
    - Program works without XML file at all.
    - Program uses Java based configuration.

## General requirements

None

## Hints



## Background materials

- [The Spring Framework](project/curriculum/materials/competencies/java-spring-basics/about-spring.md.html)
- [Spring IoC](project/curriculum/materials/competencies/java-spring-basics/spring-ioc.md.html)
- [Inversion of control containers](project/curriculum/materials/competencies/enterprise-architecture/inversion-of-control-containers.md.html)
- [SOLID principles](project/curriculum/materials/pages/general/solid-videos.md)
- [SOLID principles revisited](project/curriculum/materials/pages/general/solid-principles-revisited.md)
- [Passing command line arguments in IntelliJ](https://youtu.be/kAAbdoq1to8)