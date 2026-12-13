# Cloud Computing and Simulated Network Basics

## What is this project?
This is a small simulated network that helps us understand how the internet and cloud computing work behind the scenes. Think of it as a miniature model of a home or office network connected to the wider world. In this setup, a local network made up of computers, wireless access points, and a switch connects through a DSL modem to a cloud that represents the internet, with a server sitting safely on the internet side ready to answer requests.

## Server (Server-PT)
A server is a powerful computer that provides services, such as web pages, DNS, or DHCP, to other devices that ask for them. (A service is simply a helpful program running on a computer that responds to requests from other devices.)

## PCs and Laptops
These are the clients. They are the devices we use every day to ask the server for things, like loading a website or opening a file.

## Switch
A switch connects the wired devices in the local network and sends data only to the port that needs it. (A port is a physical plug socket on a networking device where cables connect.)

## Access Point
An access point works like a switch, but wirelessly, so laptops and phones can join without cables. It extends the same network. It is not a router, because it does not connect different networks together.

## DSL Modem (DSL-Modem-PT)
A DSL modem is a translator. "Modem" means modulator-demodulator. Going out, it turns digital data into waves that travel over a phone-line-style connection. Coming in, it turns those waves back into digital data. It does not route or make decisions.

## Cloud (Cloud-PT)
The cloud is a stand-in for the internet or the service provider's network. It hides all the routing in between, so we can focus on our own network. Its ports must be linked in its config tab, or nothing passes through.

## How Data Flows
A PC or laptop sends a request. The access point or switch passes it to the modem. The modem converts it, the cloud forwards it, and the server replies along the same path in reverse.

## Analog vs Digital
Only the phone line and the WiFi radio use waves. (Waves are continuous signals that represent information smoothly, like sound waves.) Most of the rest of the internet is digital, meaning it uses discrete pulses of electricity or light representing ones and zeros.

## My Configuration
The server has a fixed IP address (`192.168.10.1`) and a default gateway (`192.168.10.2`) in the same network. (An IP address is a unique numerical label assigned to every device connected to a computer network.) The PCs get their addresses automatically through DHCP. (DHCP is a protocol that automatically hands out network addresses to devices so people do not have to set them up manually.) There are two access points, each with three PCs connected wirelessly.

## Quick Summary
When you use a laptop or PC, your request travels through the local switch or wireless access point to the DSL modem, which translates digital data into waves to cross the phone line. The cloud carries this data across the internet to the server, which processes your request and sends the reply back along the exact same path in reverse.
