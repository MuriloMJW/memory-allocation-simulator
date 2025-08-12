# Memory Allocation Simulator

This project is a Java application that simulates how an operating system manages memory using different allocation strategies. It provides a visual and interactive way to understand the First Fit and Best Fit algorithms, showing how processes are added and removed from a fixed memory space.

<img width="2230" height="1328" alt="Screenshot_3" src="https://github.com/user-attachments/assets/75f9e633-153f-4ddd-9eb6-4a85feba401d" />


## Features

* **Visual Simulation**: The graphical user interface (GUI) built with Java Swing displays a memory grid, where each block represents a memory unit. Processes are visualized with different colors and sizes.
* **First Fit Algorithm**: Simulates the First Fit strategy, which allocates a process to the first available block of memory large enough to hold it.
* **Best Fit Algorithm**: Simulates the Best Fit strategy, which searches for the smallest available memory block that a process can fit into.
* **Dynamic Process Management**: The simulator generates a queue of processes with random sizes and durations, mimicking a real-world workload.
* **Real-time Metrics**: Tracks and displays key metrics such as the number of processes added, removed, and the current level of memory fragmentation.
* **Multi-threading**: The simulation uses multiple threads to handle different tasks, such as inserting and removing processes, and updating the fragmentation display, providing a responsive experience.

## How to Run

1.  **Clone the Repository:**
    ```bash
    git clone [https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git](https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git)
    ```
2.  **Open in an IDE:**
    Open the project in your favorite Java IDE (e.g., IntelliJ IDEA, Eclipse, NetBeans).
3.  **Run the Main Class:**
    Locate the `MemoriaUI.java` file and run it. The application window will appear.
4.  **Start the Simulation:**
    Click the "Play" button to start the simulation. You can then observe how the memory is allocated and deallocated according to the chosen algorithm (via the checkbox).

## Project Structure

* `MemoriaUI.java`: The main class responsible for the graphical interface and the core logic of the simulation. It handles the memory grid, buttons, and text displays.
* `Processo.java`: A simple data class representing a process, storing its ID, size, color, and lifetime.
* `InsProc.java`: A thread that handles the logic for inserting new processes from the queue into the memory, based on the selected algorithm.
* `RemProc.java`: A thread created for each process that monitors its lifetime and triggers its removal from memory when the time expires.
* `Frag.java`: A thread that runs continuously to calculate and update the current level of memory fragmentation on the GUI.
