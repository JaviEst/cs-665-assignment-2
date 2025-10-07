
| CS-665       | Software Design & Patterns |
|--------------|----------------------------|
| Name         | Javier Esteban de Celis    |
| Date         | 10/05/2025                 |
| Course       | Fall                       |
| Assignment # | 2                          |

# Assignment Overview
This assignment focuses on developing a notification system for a collaborative delivery service in a busy city. The system connects local retailers with freelance drivers (van, taxi, and scooter drivers) to facilitate product deliveries to customer destinations. The primary objective is to create an efficient notification mechanism that broadcasts delivery requests from stores to all available drivers in the network.


# GitHub Repository Link:
https://github.com/JaviEst/cs-665-assignment-2

# Implementation Description

## Flexibility
The implementation demonstrates high flexibility through several design choices:

1. **Observer Pattern Implementation**: The use of the Observer pattern allows for loose coupling between shops (subjects) and drivers (observers). This means:
   - New types of observers (different types of delivery personnel) can be easily added without modifying existing code
   - Additional subject types (different types of shops or request sources) can be introduced by implementing the DeliverySubject interface
   - The notification mechanism remains consistent regardless of the number or types of observers

2. **Extensible Class Structure**:
   - The `DeliveryRequest` class is designed to be easily extended with additional attributes if needed
   - The `Driver` class can be subclassed to create specialized driver types with unique behaviors
   - New shop types can be created by extending the base `Shop` class

## Simplicity and Understandability
The implementation prioritizes clarity and maintainability:

1. **Clear Class Responsibilities**:
   - Each class has a single, well-defined responsibility (Shop manages requests, Driver handles notifications, DeliveryRequest stores delivery information)
   - Method names are descriptive and self-documenting (e.g., `registerObserver`, `createDeliveryRequest`)
   - Complex operations are broken down into smaller, manageable methods

2. **Comprehensive Documentation**:
   - All classes and major methods include detailed JavaDoc comments
   - Code includes strategic comments explaining complex logic or business rules
   - The test suite serves as documentation of expected behavior

## Avoiding Duplication
Code duplication is minimized through:

1. **Interface Usage**: 
   - Common behaviors are defined in interfaces (`DeliveryObserver`, `DeliverySubject`)
   - Shared functionality is implemented once and reused across different classes

2. **Centralized Logic**:
   - Notification logic is centralized in the Shop class
   - Driver status management is handled uniformly through the Driver class
   - Common data structures are defined once and reused

## Design Pattern
The Observer pattern was chosen for this implementation because:

1. **Perfect Match for Requirements**:
   - Naturally models the one-to-many relationship between shops and drivers
   - Provides a clean way to broadcast notifications to multiple recipients
   - Allows for dynamic registration and deregistration of drivers

2. **Benefits**:
   - Loose coupling between shops and drivers
   - Easy to add or remove participants without affecting other parts of the system
   - Supports dynamic relationships between objects at runtime
   - Provides a standardized way of communication between objects

This pattern effectively solves the core problem of notifying multiple drivers about delivery requests while maintaining clean separation of concerns and allowing for future extensibility.


# Run the Application
This time around neither a console nor a ui interface has been implemented. Therefore, the user can only run the tests for the delivery system.

To run the program you will first need to compile the code by running the following command:
```bash
mvn clean compile
```

Once the above is successfully ran, you can run the tests by running the following command:
```bash
mvn clean test
```


# Maven Commands

We'll use Apache Maven to compile and run this project. You'll need to install Apache Maven (https://maven.apache.org/) on your system. 

Apache Maven is a build automation tool and a project management tool for Java-based projects. Maven provides a standardized way to build, package, and deploy Java applications.

Maven uses a Project Object Model (POM) file to manage the build process and its dependencies. The POM file contains information about the project, such as its dependencies, the build configuration, and the plugins used for building and packaging the project.

Maven provides a centralized repository for storing and accessing dependencies, which makes it easier to manage the dependencies of a project. It also provides a standardized way to build and deploy projects, which helps to ensure that builds are consistent and repeatable.

Maven also integrates with other development tools, such as IDEs and continuous integration systems, making it easier to use as part of a development workflow.

Maven provides a large number of plugins for various tasks, such as compiling code, running tests, generating reports, and creating JAR files. This makes it a versatile tool that can be used for many different types of Java projects.

## Compile
Type on the command line: 

```bash
mvn clean compile
```



## JUnit Tests
JUnit is a popular testing framework for Java. JUnit tests are automated tests that are written to verify that the behavior of a piece of code is as expected.

In JUnit, tests are written as methods within a test class. Each test method tests a specific aspect of the code and is annotated with the @Test annotation. JUnit provides a range of assertions that can be used to verify the behavior of the code being tested.

JUnit tests are executed automatically and the results of the tests are reported. This allows developers to quickly and easily check if their code is working as expected, and make any necessary changes to fix any issues that are found.

The use of JUnit tests is an important part of Test-Driven Development (TDD), where tests are written before the code they are testing is written. This helps to ensure that the code is written in a way that is easily testable and that all required functionality is covered by tests.

JUnit tests can be run as part of a continuous integration pipeline, where tests are automatically run every time changes are made to the code. This helps to catch any issues as soon as they are introduced, reducing the need for manual testing and making it easier to ensure that the code is always in a releasable state.

To run, use the following command:
```bash
mvn clean test
```


## Spotbugs 

SpotBugs is a static code analysis tool for Java that detects potential bugs in your code. It is an open-source tool that can be used as a standalone application or integrated into development tools such as Eclipse, IntelliJ, and Gradle.

SpotBugs performs an analysis of the bytecode generated from your Java source code and reports on any potential problems or issues that it finds. This includes things like null pointer exceptions, resource leaks, misused collections, and other common bugs.

The tool uses data flow analysis to examine the behavior of the code and detect issues that might not be immediately obvious from just reading the source code. SpotBugs is able to identify a wide range of issues and can be customized to meet the needs of your specific project.

Using SpotBugs can help to improve the quality and reliability of your code by catching potential bugs early in the development process. This can save time and effort in the long run by reducing the need for debugging and fixing issues later in the development cycle. SpotBugs can also help to ensure that your code is secure by identifying potential security vulnerabilities.

Use the following command:

```bash
mvn spotbugs:gui 
```

For more info see 
https://spotbugs.readthedocs.io/en/latest/maven.html

SpotBugs https://spotbugs.github.io/ is the spiritual successor of FindBugs.


## Checkstyle 

Checkstyle is a development tool for checking Java source code against a set of coding standards. It is an open-source tool that can be integrated into various integrated development environments (IDEs), such as Eclipse and IntelliJ, as well as build tools like Maven and Gradle.

Checkstyle performs static code analysis, which means it examines the source code without executing it, and reports on any issues or violations of the coding standards defined in its configuration. This includes issues like code style, code indentation, naming conventions, code structure, and many others.

By using Checkstyle, developers can ensure that their code adheres to a consistent style and follows best practices, making it easier for other developers to read and maintain. It can also help to identify potential issues before the code is actually run, reducing the risk of runtime errors or unexpected behavior.

Checkstyle is highly configurable and can be customized to fit the needs of your team or organization. It supports a wide range of coding standards and can be integrated with other tools, such as code coverage and automated testing tools, to create a comprehensive and automated software development process.

The following command will generate a report in HTML format that you can open in a web browser. 

```bash
mvn checkstyle:checkstyle
```

The HTML page will be found at the following location:
`target/site/checkstyle.html`
