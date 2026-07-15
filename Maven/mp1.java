package Maven;

public class mp1 {
    
    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}


// Apache Maven is a project management and build automation tool that manages dependencies and versions, etc.


// History of build tools
// First was make
// Then came Ant which was pretty good and could solve challenges faced by java developers but as complexity of project increases, it had certain drawbacks like too much dependent on configuration hence a need for an enhanced build tool was needed.
// Then came maven. Maven is the most used build management tool.
// Then came Gradle which is the newest tool introduced in the market and it has addresses issues with ant and maven.



//  Maven is a build automation tool and project management tool that simplifies the sdlc.
// Maven helps manage build lifecycle of a project by creating entities like goals and phases using which we can simplify project development process. It also defines a project structure (convention over configuration) thereby automating the build process. It also manages dependencies.

// Key Features of Maven:
//  1.)Dependency Management
//  2.)Build Automation(Automates the build process which includes compiling source code, running tests, packaging and deploying the project)
//  3.)Project Lifecycle Management(It defines a series of build phases and goals making it easy to understand and execute project's lifecycle.)
//  4.)Convention over configuration(Maven follows conventions that allow projects to be built with minimal configuration. Eg. source code should be in 'src/main/java' directory)
//  5.)Extensible: Maven is extensible, allowing users to create custom plugins and configurations to meet specific project needs.


// Common Terminologies used by Maven

// 1.)Project: The folder or a software project managed by Maven. Each project is uniquely identified by GAV(Group ID, Artifact ID, Version ID)

// 2.)POM(Project Object Model): The POM is an xml file that contains project configuration and metadata, including dependencies, plugins and build settings.

// 3.)Dependency: A library or module required for the project to build and run successfully. They're defined in POM file.

// 4.)Repository: A location either local or remote where Maven stores project dependencies. The local repository is typically located in the '.m2/repository' directory.

// 5.)Plugin: A set of goals that can be executed during the build process. Plugins provide additional functionality such as compiling source code or creating JAR files.

// my-project/
//     |--src/
//     |    |--main/
//     |    |    |--java/
//     |    |    |--resources/
//     |    |--test/
//     |    |    |--java/
//     |    |    |--resources/
//     |    |
//     |--target/
//     |--pom.xml


// src/main: contains main application code
// src/test: contains test code
// target: The build output directory where compiled classes and packaged artifacts are placed.
// pom.xml: contains project configuration.

// pom.xml contains:
//  1.) Project Metadata: group id, artifact id, version, packaging
//  2.) Dependencies: JARs, WARs
//  3.) Build Plugins: Compiler plugin, Surefire Plugin
//  4.) Profiles: Development, Testing, Production
//  5.) Repositories: Central, Snapshot
//  6.) Other Sections

// Maven also support inheritance and aggregation like we create dependency between different maven modules. We can create complex projects like multi module maven projects. <Parent Tag> is used for it.

// Reporting is used for document generation.


// Super POM is the maven's default POM that will be inherited by all the maven projects.

// Project specific POM + Maven's Super POM = Effective POM



// Dependency: 