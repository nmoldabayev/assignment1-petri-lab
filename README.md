# Petri Dish Simulation

A simple object-oriented Java simulation of microbial life in a Petri dish. The project models individual microbes (energy consumption, feeding, division, and death) as well as colony management across simulation ticks.

## Project Structure

- `src/Microbe.java` — represents a single microbe with validation, metabolism, feeding, and binary division.
- `src/PetriDish.java` — manages a fixed-capacity array of microbes, simulation ticks, statistics, and cleanup of dead cells.
- `src/Main.java` — runs a 6-tick demonstration scenario with feeding and colony reports.
- `src/PetriTests.java` — unit tests covering constructors, edge cases, division, statistics, and tick behavior.

## Class Diagram (UML)

```mermaid
classDiagram
    class Microbe {
        -String name
        -String species
        -int energy
        -double size
        -int generation
        -boolean alive
        +Microbe(String name, String species, int energy, double size)
        +Microbe(String name, String species)
        +getName() String
        +getSpecies() String
        +getEnergy() int
        +getSize() double
        +getGeneration() int
        +isAlive() boolean
        +setName(String name) boolean
        +setSize(double size) boolean
        +eat(int food) boolean
        +metabolism() int
        +live() void
        +canDivide() boolean
        +divide() Microbe
        +toString() String
    }

    class PetriDish {
        -String label
        -Microbe[] slots
        -int count
        -int tickNumber
        +PetriDish(String label, int capacity)
        +getLabel() String
        +getTickNumber() int
        +getCount() int
        +getCapacity() int
        +add(Microbe m) boolean
        +get(int index) Microbe
        +feedAll(int portion) void
        +countAlive() int
        +strongest() Microbe
        +averageEnergy() double
        +tick() int
        +removeDead() int
        +printReport() void
        +toString() String
    }

    PetriDish "1" o-- "0..*" Microbe : contains
```

## How to Run

Compile and run `Main.java` to view the simulation demo, or run `PetriTests.java` to execute all 12 test cases:

```bash
javac src/*.java
java -cp src Main
java -cp src PetriTests
```