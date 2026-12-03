# CS662 - Homework 6
Jose Leal
U30378801

## Assignment Overview
To complete this assignment I chose to rebuild my Homework 2 assignment using **Ant** and **Maven** as the two build tools which we learned about this semester. Both Ant and Maven automate the following:

**Copy** the source files
**Compile** the source code
**Package** the compiled classes into a **.jar**

Both the Ant and Maven implementations output a jar that directly runs the main() method

I did not change any code from my Homework 2 submission, I just cloned my assignment, which is why the package is called met622.homework2 instead of homework6. For this assignment I just added build configuration for both tools.

## Quick summary of the program
It calls the **Bored API** (https://bored-api.appbrewery.com/filter?type=education) and then records the JSON response. It then uses regex to count how often these three words appear:
Learn
Hours
Language
And then prints the count for each one, as well as the search history.

## Requirements
JDK 26
Apache Ant
Apache Maven

## Project Structure

#### src/main/java/met622/homework2/ (original HW2 files, unchanged)
APICall.java (main class)
ResponseFileReader.java
SearchHistory.java
WordSearcher.java

#### metcs622_HW6_Jose_Leal/
build.xml (Ant build script)
build.properties (Ant constants)
pom.xml (Maven build configuration)
README.md

Both Maven and Ant look to **src/main/java** for the source code, so the tools just need to write to their own output folders target/ for Maven, and build/ and dist/ for Ant, meaning that both tools can work without causing any errors for the other.

## Apache Ant Build

In the project root, run:
```
ant
```

Run the Ant jar:
```
java -jar dist/metcs622-hw6.jar
```

## Apache Maven Build
In the project root, run:
```
mvn clean package
```

Run the Maven jar:
```
java -jar target/metcs622-hw6.jar
```


