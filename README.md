# Network Packet Monitoring using Cisco Packet Tracer and Java

A networking project demonstrating packet transmission using Cisco Packet Tracer and network interface monitoring using Java.

---

## Project Overview

This project demonstrates how packets travel across a network and how network interfaces can be analyzed using Java.

The project consists of two components:

1. **Cisco Packet Tracer Simulation**
2. **Java Network Analyzer**

The Cisco Packet Tracer simulation models packet transmission between two networks, while the Java program analyzes the system's network interfaces and IP addresses.

---

## Network Topology

The simulated network contains the following devices:

PC0 → Switch → Router → PC1

Two different networks are connected through a router.

### Network Configuration

| Device        | IP Address  |
| ------------- | ----------- |
| PC0           | 192.168.1.2 |
| Router (G0/0) | 192.168.1.1 |
| Router (G0/1) | 192.168.2.1 |
| PC1           | 192.168.2.2 |

The router forwards packets between the two networks.

---

## Protocols Used

### ARP (Address Resolution Protocol)

ARP is used to map an IP address to a MAC address. When a device sends a packet, it first discovers the MAC address of the destination device using ARP.

### ICMP (Internet Control Message Protocol)

ICMP is used for network diagnostics. The `ping` command uses ICMP Echo Request and Echo Reply messages to check connectivity between devices.

### IP (Internet Protocol)

IP provides addressing and routing for packets traveling across networks.

---

## Cisco Packet Tracer Simulation

The Cisco Packet Tracer simulation demonstrates:

* Packet transmission
* Routing between two networks
* ARP communication
* ICMP ping requests and replies
* Packet inspection using simulation mode

Packet flow:

PC0 → Switch → Router → PC1
PC1 → Router → Switch → PC0

---

## Java Network Analyzer

The Java program retrieves network interface information from the system.

Functions of the program:

* Detect network interfaces
* Retrieve IP addresses
* Display interface information in the terminal

The program uses Java networking libraries:

* `java.net.NetworkInterface`
* `java.net.InetAddress`

---

## How to Run the Java Program

Compile the program:

```
javac NetworkAnalyzer.java
```

Run the program:

```
java NetworkAnalyzer
```

The program will display network interface names and IP addresses in the terminal.

---

## Applications

This project demonstrates concepts used in:

* Network monitoring
* Packet analysis
* Network troubleshooting
* Cybersecurity packet inspection

These concepts are also used in tools such as Wireshark.

---

## Author

MD SAMEER AHMED
B.Tech Electronics and Communication Engineering
