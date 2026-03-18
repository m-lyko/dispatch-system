<div align="left">

# Simple 🚒 Dispatch System for Cracow

**This simulation visualizes the dynamic dispatching logic, coordinating trucks from different fire stations to handle various incident types based on geographic positioning.**

</div>

<div align="center">

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)](https://gradle.org/)
[![JUnit 5](https://img.shields.io/badge/JUnit%205-25A162?style=for-the-badge&logo=junit5&logoColor=white)](https://junit.org/junit5/)
[![Swing](https://img.shields.io/badge/Swing-0073B7?style=for-the-badge&logo=java&logoColor=white)](https://docs.oracle.com/javase/tutorial/uiswing/)
[![SLF4J](https://img.shields.io/badge/-SLF4J-ffcf9f?style=for-the-badge&labelColor=242970)](https://www.slf4j.org/)
[![LOGBACK](https://img.shields.io/badge/-logback-242970?style=for-the-badge&labelColor=007acc&link=https%3A%2F%2Fwww.slf4j.org%2F&link=https%3A%2F%2Fwww.slf4j.org%2F)](https://logback.qos.ch/)

</div>
<br>
<p align="center">
<img src="assets/visualization.webp" alt="Visualization" width="80%"/>
<br>
</p>

### 🚀 How to run

**0. Prerequisites:**
<br>Java 17+ installed on your machine.

**1. Clone the repository**
<br>https://github.com/m-lyko/dispatch-system

**2. Run the application**

```bash
#Linux / macOs: 
./gradlew run

#Windows: 
gradlew.bat run
```
<br>

**3. Run the tests**

```bash
# Linux / macOs
./gradlew test

# Windows
gradlew.bat test
```
<br>

### ✨ Key features

The main goal of this project is to simulate the real-time operations of a fire department dispatch center and its subordinate units in the city of Cracow. Beyond basic simulation, the system addresses the following key challenges:
* `Dynamic Resource Allocation`
<br>    Automatically determining the required number of fire trucks based on the type of the incident (e.g., Fire vs. Local Emergency).

* `Geographic Optimization`
<br>    Calculating distances to always dispatch the closest available units to the incident coordinates.

* `State & Fleet Management`
<br>    Tracking the exact operational state of every truck in the city (Idle, En Route, On Scene, Returning) to prevent double-dispatching and ensure area coverage.
    
* `Real-Time Monitoring`
<br>    Providing a simplified, live graphical representation of the simulation and unit movements.

### 🏗️ Applied Design Patterns

* **State Pattern**

    Enables keeping track of what a fire truck is doing at any given moment. This pattern dynamically manages the vehicle's lifecycle, transitioning it between states: `Idle`, `EnRoute`, `Action`, and `Returning`.

* **Strategy Pattern**
 
    Responsible for letting the system know how many trucks are needed to handle a specific event. Depending on the type of incident, the appropriate logic is dynamically selected (e.g., `FireStrategy` for fires or `EmergencyStrategy` for other accidents).

* **Observer Pattern**

    Used by the `DispatchCenter` to notify stations about new incidents.

* **Iterator Pattern**

    Serves to find the closest stations. Implemented via a custom `DistanceIterator`, which sorts fire stations based on their geographical distance from the incident location.

* **Repository Pattern**

    Separates the pure business logic of the application from the data layer. Thanks to this, the system gains a convenient and clear API for loading information about fire stations (e.g., from CSV files) without mixing it with the main code.


### 💡 Future Improvements

* **Real-Distance Travel Time Calculations**

    Currently, the travel time for a dispatched unit in the `EnRouteState` is partially randomized. A significant enhancement would be to tie the travel duration directly to the physical spherical distance calculated between the station and the incident, assuming a constant average speed for emergency vehicles.

* **Configuration Refactoring (Dependency Injection)**

    Presently, simulation parameters are loaded into static variables within the `SimulationConfig` class. Refactoring this to use Dependency Injection would seperate the components and significantly improve the application's unit testability.

* **Algorithm optimalization (Refactoring with Java Streams)**

    At present, the `DistanceIterator` eagerly sorts the entire list of fire stations upfront to find the closest units. A more modern and idiomatic improvement would be to replace this custom iterator logic with Java Streams. Utilizing the Stream API would allow for lazy evaluation, making the code much more readable, declarative, and efficient when filtering and limiting the required number of closest stations.

    <br>Idea based on: http://retsuz.pl/wp-content/uploads/2021/11/lab5.pdf 
    <br>(accessed: 2026-03-16)