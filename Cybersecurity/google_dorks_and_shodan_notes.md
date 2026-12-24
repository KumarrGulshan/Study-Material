# Google Dorks, Shodan & Reconnaissance Notes

This document provides simple, clear, and structured notes on Google search operators, Shodan device reconnaissance, command syntax, authorization scopes, and safe ethical hacking methodologies, based on [`Cybersecurity/google_dorks_and_shodan_notes.md`].

---

## Table of Contents
1. [`Google Search Operators & Commands`]
2. [`Shodan Command & Query Syntax`]
3. [`Network & Banner Grabbing Commands`]
4. [`Rules of Engagement & Professional Audit Scoping`]
5. [`Safe Learning & Practice Platforms`]

---

## 1. Google Search Operators & Commands

Google Dorks are advanced search operators used to filter search results precisely. They are essential tools for Open Source Intelligence (OSINT) and authorized security assessments.

### Core Operators & Command Examples

*   [`site:`]
    *   **Command Example**: 
        ```text
        site:github.com "spring boot" gateway
        ```
    *   **Description**: Restricts searches to a specific domain or website to scope results.

*   [`intitle:`]
    *   **Command Example**: 
        ```text
        intitle:"spring boot" tutorial site:baeldung.com
        ```
    *   **Description**: Requires the keyword to appear in the webpage's HTML title.

*   [`inurl:`]
    *   **Command Example**: 
        ```text
        inurl:careers site:paytm.com
        ```
    *   **Description**: Requires the keyword to appear within the URL path (e.g., finding career or login pages).

*   [`filetype:`]
    *   **Command Example**: 
        ```text
        filetype:pdf "java interview questions" site:edu
        ```
    *   **Description**: Filters results to specific document formats like PDFs or DOCX.

*   [`cache:`]
    *   **Command Example**: 
        ```text
        cache:baeldung.com
        ```
    *   **Description**: Shows Google's saved copy of a page. Note that [`Google shut down cache links in 2024`]; use [`Wayback Machine`] (`web.archive.org`) as the modern alternative.

*   [`Double Quotes (" ")`]
    *   **Command Example**: 
        ```text
        "spring boot interview questions"
        ```
    *   **Description**: Forces exact phrase matching without fuzzy guessing.

*   [`Combined Advanced Query`]
    *   **Command Example**: 
        ```text
        site:linkedin.com/jobs intitle:"java developer" "Noida" "fresher"
        ```

---

## 2. Shodan Command & Query Syntax

Shodan searches internet-connected devices, servers, webcams, and routers using specialized parameters.

### Shodan Query Commands
*   [`product:`]
    *   **Command Example**: `product:"Apache httpd"` or `product:nginx version:1.18`
    *   **Description**: Searches by server software and exact version number.
*   [`port:`]
    *   **Command Example**: `port:3389` (Windows RDP) or `port:502` (Modbus industrial control systems)
    *   **Description**: Filters results by open network ports.
*   [`country:`] / [`city:`]
    *   **Command Example**: `country:"IN" city:"Mumbai"`
    *   **Description**: Filters results geographically by country code and city.
*   [`org:`]
    *   **Command Example**: `org:"Reliance Jio"`
    *   **Description**: Searches by the organization owning the IP range.
*   [`has_screenshot:true`]
    *   **Command Example**: `has_screenshot:true webcam`
    *   **Description**: Filters for results where Shodan successfully grabbed a visual screenshot of the open port.

---

## 3. Network & Banner Grabbing Commands

Commands used during active reconnaissance and service enumeration:

*   [`Netcat (nc)`]
    *   **Command Examples**:
        ```bash
        nc -v scanme.nmap.org 22
        nc scanme.nmap.org 80
        ```
    *   **Description**: Grabs SSH banners or connects to web ports to manually test services.
*   [`Telnet`]
    *   **Command Example**:
        ```bash
        telnet scanme.nmap.org 25
        ```
    *   **Description**: legacy plain-text utility for interacting with network services and triggering error messages.
*   [`Ping & TTL`]
    *   **Command Example**:
        ```bash
        ping -c 4 8.8.8.8
        ```
    *   **Description**: Tests reachability and analyzes TTL values (`TTL=64` for Linux/Unix, `TTL=128` for Windows).
*   [`Traceroute`]
    *   **Command Example**:
        ```bash
        traceroute google.com
        ```
    *   **Description**: Maps packet routing hops across networks.

---

## 4. Rules of Engagement & Professional Audit Scoping

Authorized internal auditing requires strict legal and structural boundaries before any technical work begins:

1.  [`Scope Definition`] - Explicitly listing target domains, IP ranges, and assets.
2.  [`Authorized Testing Types`] - Specifying permitted methods (excluding disruptive denial-of-service tests).
3.  [`Time Windows`] - Agreeing on precise dates and hours for testing to prevent false incident response alarms.
4.  [`Emergency Contacts`] - Maintaining immediate escalation channels if production systems are impacted.
5.  [`Legal Sign-off`] - Written authorization from authorized corporate leadership.

---

## 5. Safe Learning & Practice Platforms

To gain practical penetration testing and recon experience legally without risk:

*   [`TryHackMe`] - Guided beginner labs, interactive rooms (including Jr Penetration Tester path and Shodan room).
*   [`Hack The Box`] - Advanced realistic target machines and capture-the-flag environments.
*   [`PortSwigger Web Security Academy`]- Comprehensive web security vulnerability training.
