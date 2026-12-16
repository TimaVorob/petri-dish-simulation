PROJECT: PETRI DISH SIMULATION

PROJECT OVERVIEW
Description:
-The assignment consists of Java environment setup, object-oriented program implementation, unit testing, a report on the simulation, and an upload to a GitHub repository.

Purpose:
-The Petri dish simulation has a purpose of assessing the skill of modeling real-world objects using Java classes, encapsulating state with private fields, validating inputs, and managing fixed-size arrays without dynamic collections.

Functionality summary:
-The program creates a PetriDish container with a fixed capacity and populates it with Microbe objects of different species, sizes, and initial energies. During each simulation tick, living microbes consume energy based on their size, divide into next-generation daughters when energy reaches the division threshold, and get removed from the array without leaving gaps when cleanup is triggered.

Environment and program structure

-Development environment used is standard Java SE (JDK) compiled manually from the command line using "javac" and executed with "java". No external libraries, packages, or dynamic list collections (such as ArrayList) were used.

-Program structure is divided into four source files inside the "src" folder:
"Microbe.java" -> models an individual organism with its state and lifecycle behavior.
"PetriDish.java" -> manages a fixed-size array of Microbe slots and runs simulation ticks.
"Main.java" -> serves as the entry point ("public static void main(String[] args)") that runs a 20-tick colony simulation.
"PetriTests.java" -> serves as a standalone verification suite that checks normal, boundary, and invalid cases.

-Encapsulation is enforced by marking all fields in Microbe and PetriDish as "private". External classes cannot modify energy, size, or array slots directly—instead, all changes go through validated constructors, setters, and lifecycle methods so invalid states (such as negative food, out-of-range sizes, or array gaps) are prevented.

Design and Class Structure

Microbe class fields and behavior:
-name (String) and species (final String) identify the microbe, falling back to "microbe" and "unknown" if blank or null.

-energy (int) is constrained to [0, 100] (defaulting to 50), while size (double) is constrained to [0.5, 10.0] (defaulting to 1.0).

-generation (int) starts at 1, and alive (boolean) starts as true.

-metabolism() calculates energy burn per tick as "(int) Math.ceil(size * 3.0)", meaning larger microbes burn energy much faster and starve sooner when food stops.

-eat(int food) adds positive food portions up to the ceiling of 100 while guarding against integer overflow ("food >= 100 - energy").

-divide() checks if the microbe is alive with energy >= 80, halves the parent's energy, and returns a new daughter named "name + -g + (generation + 1)" with incremented generation.

PetriDish class array management:

-slots (final Microbe[]) is a fixed-size array with capacity in [1, 100] (defaulting to 10), tracked by count (int) and tickNumber (int).

-tick() increments tickNumber and snapshots "before = count" so every living microbe runs live() first, and only microbes that existed before the tick can divide—preventing newborn daughters from dividing on the same tick they are born.

-removeDead() compacts the array in-place using two indices ("readIndex" and "writeIndex"), shifting surviving microbes to the left in their original order, setting freed trailing slots to null, and updating count so no gaps remain.

UML Class Diagram:
![classes](docs/classes.png)

Simulation Output and Testing

SCREENSHOTS
![Simulation Output](docs/screenshots/Main.png)
![Test Results](docs/screenshots/PetriTests.png)

Testing summary:

-PetriTests.java runs 15 checks covering normal behavior (constructor fields, metabolism rounding, division energy splitting, dish statistics), boundary conditions (energy 0 death on live(), size 0.5 and 10.0, energy 80 division threshold, odd energy 81 splitting into 40 and 40), and invalid inputs (blank strings, NaN sizes, negative food, integer overflow protection, and gap-free array compaction after removeDead()).

Instructions to Compile and Run

Environment configuration:

-Language: Java (JDK)

-Source folder: src/

-Compiled output folder: out/

How to compile and run:

1-Open a terminal in the root directory of the repository.

2-Compile all source files into the "out" directory:
javac -d out src/*.java

3-Run the main colony simulation:
java -cp out Main

4-Run the automated tests:
java -cp out PetriTests

AI Usage Disclosure


-AI tool used: Gemini (model Hydrogen).

-What it was used for: Clarifying assignment specifications, verifying edge-case validation rules (such as integer overflow protection in eat() and array compaction without gaps), explaining the UML diagram structure.

-Parts of the code assisted: Assisted with reviewing logic and edge cases across Microbe.java and PetriTests.java, while all class designs, simulation parameters, species names, and final code edits were written, tested, and verified manually.

Reflection:

I learned how object-oriented design separates responsibilities between an individual entity (i.e Microbe) and a container managing a collection of entities (i.e PetriDish).
Another important thing I considered is learning array compaction without the use of ArrayList. Even without much practice, it was much more comfortable to use in theory, so usage of pointer arrays for reallocation of alive microbes inside the actual array gave good practice on loops and if statements.
While implementing the program, the trickiest details were handling edge cases cleanly—such as ensuring tick() processes all live() calls before any divide() calls, and preventing newborn daughters from dividing immediately on the tick they were created. Writing dedicated boundary and invalid tests in PetriTests helped catch formatting and logic bugs early before finalizing the simulation.
