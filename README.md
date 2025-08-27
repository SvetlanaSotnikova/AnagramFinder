# Anagram Finder

## Description
This program reads words from a file and groups them into anagrams.  
Example:

Input:
act
cat
tree
race
care
acre
bee

Output:
act cat
acre care race
tree
bee



## Requirements
- Java 21+
- Maven 3.9+

## Build
use these commands in your terminal

`mvn clean package`

`mvn exec:java "-Dexec.mainClass=app.Main" "-Dexec.args=sample.txt"`

or using the JAR

`java -cp target/anagram-finder-1.0-SNAPSHOT.jar app.Main sample.txt`

