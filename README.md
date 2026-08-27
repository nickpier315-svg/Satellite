# 📡 Satellite Telemetry Processor (Java & Python Simulation)

A dual-implementation lightweight simulation of a **Ground Segment Telemetry Processor** designed to parse and monitor real-time health data from orbiting satellites. This project showcases a comparative approach to building aerospace ground software using both standard backend infrastructure (**Java**) and rapid scripting environments (**Python**).

---

## 🚀 Overview

In satellite communications, the ground segment continuously ingests telemetry packets containing vital diagnostics. This project simulates the parsing, timestamps processing, and safety-threshold validation of critical onboard parameters, including:
* **Satellite ID Identification**
* **Battery State of Charge (SoC)**
* **Onboard Computer (OBC) CPU Temperature**
* **Solar Array Deployment Status**
* **Deterministic Event Timestamping**

---

## 🛠️ Tech Stack & Key Features

* **Java Implementation:** Built using a strictly structured Object-Oriented Approach (OOP) to reflect the safety, type-safety, and robustness required in heavy mission control infrastructure (e.g., ESA/NASA ground networks).
* **Python Implementation:** Leverages pythonic syntax for rapid test orchestration, formatting telemetry streams with high readability (`f-strings`), and flexible logical handling (`elif`/`or`).
* **Built-in Safety Checks:** Both implementations dynamically flag out-of-bounds parameters, simulating critical ground control alerts such as **OBC Overheating** (>85°C) and **Low-Battery Critical Faults** (<15%).

---

## 📂 Project Structure

```text
├── Telemetria.java      # Java Telemetry processing class and simulation main loop
├── telemetria.py        # Python equivalent with modular object implementation
└── README.md            # Project documentation
```

---

## ⚙️ How to Run

### Java Version
Compile and run the main entry point:
```bash
javac Satellite.java
java Satellite
```

### Python Version
Ensure you have Python 3 installed, then execute:
```bash
python telemetria.py
```

---

## 🔮 Future Roadmap: Bridging Software & Hardware

The next phase of this personal project focuses on moving down the stack to the **Space Segment (Onboard Payload)**:
* 🎛️ **Verilog / FPGA Integration:** Designing the digital hardware logic blocks responsible for aggregating sensor data (e.g., temperature registers, battery level ADCs) into raw binary packets *before* transmission.
* 🧪 **Co-Simulation (cocotb):** Using Python to write testbenches verifying the Verilog hardware modules, bridging the gap between space hardware and ground operations software.

---
*Developed as part of an ongoing deep-dive into Satellite Communications and Embedded Aerospace Systems.*
