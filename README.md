# 💬 ScaleChat: Java Socket Chat Application

A multithreaded, real-time chat application built with **Java Socket Programming**. A central server accepts multiple clients over **TCP** and relays messages between them, using a thread-per-client model and a simple command-line interface.

![Java](https://img.shields.io/badge/Java-17+-orange?logo=openjdk)
![Protocol](https://img.shields.io/badge/Protocol-TCP-blue)
![License](https://img.shields.io/badge/License-MIT-green)

---

## 📑 Table of Contents

1. [Overview](#1-overview)
2. [Features](#2-features)
3. [Technologies Used](#3-technologies-used)
4. [Architecture](#4-architecture)
5. [Installation & Setup](#5-installation--setup)
6. [Usage](#6-usage)
7. [Project Structure](#7-project-structure)
8. [How It Works](#8-how-it-works)
9. [Troubleshooting](#9-troubleshooting)
10. [Future Enhancements](#10-future-enhancements)
11. [Contributing](#11-contributing)
12. [License](#12-license)

---

## 1. Overview

ScaleChat is a lightweight client-server chat application that enables real-time communication over a network using TCP sockets. The server listens for incoming connections, spawns a dedicated thread for each client, and broadcasts messages to all connected users. The project demonstrates core networking and concurrency concepts in Java.

## 2. Features

- 🔌 **Real-time messaging** using Java sockets (TCP)
- 👥 **Multiple concurrent clients** handled with multithreading
- 📢 **Message broadcasting** from one client to all others
- 🖥️ **Simple CLI**, with no GUI or extra setup required
- 🔁 **Reliable delivery** through TCP's ordered, connection-based transport
- 🚪 **Graceful connect and disconnect** handling

## 3. Technologies Used

| Component | Technology |
|-----------|------------|
| Language | Java (JDK 8+; 17 recommended) |
| Networking | `ServerSocket`, `Socket` |
| I/O | `InputStream` / `OutputStream`, `BufferedReader`, `PrintWriter` |
| Concurrency | `Thread` / `Runnable` (optionally `ExecutorService`) |

## 4. Architecture

```
            ┌────────────┐
            │  Client A  │──┐
            └────────────┘  │
            ┌────────────┐  │      ┌─────────────────────────┐
            │  Client B  │──┼─────▶│  Server (ServerSocket)  │
            └────────────┘  │      │  one thread per client  │
            ┌────────────┐  │      │  broadcasts messages    │
            │  Client C  │──┘      └─────────────────────────┘
            └────────────┘
```

Each client connects to the server on a fixed port. The server wraps every accepted connection in its own handler thread, so clients can send and receive independently without blocking each other.

## 5. Installation & Setup

### Prerequisites

- Java Development Kit (JDK 8 or higher) installed
  Check with: `java -version` and `javac -version`
- Basic knowledge of Java and the command line

### Steps

**1. Clone the repository**
```bash
git clone https://github.com/<your-username>/<your-repo-name>.git
cd <your-repo-name>
```

**2. Compile the Java files**
```bash
javac Server.java Client.java
```

**3. Start the server**
```bash
java Server
```

**4. Start a client** (open a new terminal window for each client)
```bash
java Client
```

## 6. Usage

1. Start the server first and wait for it to report that it is listening.
2. Launch one or more clients in separate terminals.
3. Type a message and press **Enter** to send it.
4. Messages are relayed to all other connected clients.
5. To leave, type `exit` (or press `Ctrl + C`).

**Sample session**
> Update the port, prompts, and commands above to match your implementation.

## 7. Project Structure

<your-repo-name>/
├── Server.java # Accepts connections, spawns client handlers, broadcasts messages
├── Client.java # Connects to the server; sends and receives messages
├── LICENSE # MIT License
└── README.md # Project documentation











## 8. How It Works

1. **Server start:** The server opens a `ServerSocket` on a specific port and waits in a loop for connections.
2. **Client connect:** A client creates a `Socket` using the server's IP address and port.
3. **Thread per client:** For each accepted connection, the server starts a new thread to read that client's messages.
4. **Message relay:** When a message arrives, the server forwards it to all other connected clients.
5. **Concurrent I/O:** The client uses one thread for reading user input and another for printing incoming messages, so both happen at the same time.
6. **Disconnect:** When a client leaves, the server closes its streams and socket and removes it from the active client list.

## 9. Troubleshooting

| Problem | Likely cause and fix |
|---------|---------------------|
| `Connection refused` | The server isn't running yet, or the IP or port is wrong. Start `Server` first. |
| `Address already in use` | Another process is using the port. Close it or change the port number. |
| Can't connect from another machine | Use the server's LAN IP instead of `localhost`, and allow the port through the firewall. |
| `javac` not recognized | The JDK isn't installed or isn't on your `PATH`. |

## 10. Future Enhancements

- [ ] GUI using Java Swing or JavaFX
- [ ] Encrypted communication (TLS/SSL via `SSLSocket`; end-to-end encryption)
- [ ] User authentication and unique usernames
- [ ] Private (one-to-one) messaging and chat rooms
- [ ] File transfer capability
- [ ] Thread pool (`ExecutorService`) for better scalability
- [ ] Improved error handling and logging
- [ ] Message history and timestamps

## 11. Contributing

Contributions are welcome!

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m "Add your feature"`
4. Push to your branch: `git push origin feature/your-feature`
5. Open a Pull Request

## 12. License

This project is licensed under the **MIT License**. See the [LICENSE](LICENSE) file for details.

---

⭐ If you found this project useful, consider giving it a star!
