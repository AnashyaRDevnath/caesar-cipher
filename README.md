# Caesar Cipher Studio 

![Java](https://img.shields.io/badge/Java-Swing-ED8B00?logo=openjdk&logoColor=white)
![Build Tool](https://img.shields.io/badge/Build-Apache%20Maven-C71A36?logo=apachemaven&logoColor=white)
![IDE](https://img.shields.io/badge/IDE-Apache%20NetBeans-1B6AC6?logo=apachenetbeanside&logoColor=white)
![Status](https://img.shields.io/badge/Status-Portfolio%20Project-22D3EE)

A desktop Caesar cipher tool built in Java with a custom-styled Swing GUI, supporting forward encryption, backward decryption, full 25-shift brute-force analysis, clipboard export, and an in-app **How to Use** guide dialog. Inspired by a Codédex Java cipher project and built cleanly as a standalone repository in Apache NetBeans.

## Features

* **Encryption & Decryption** — shifts alphabetic characters (`A–Z` and `a–z`) forward (`+shift`) or backward (`-shift`) while preserving letter case, spaces, digits, and punctuation.
* **Safe Alphabet Wrap-Around** — uses `Math.floorMod(..., 26)` so shifting backward or past alphabet boundaries never produces negative indices.
* **Brute-Force Key Scanner (`1–25`)** — tests and displays all 25 non-zero shifts at once so unknown cipher messages can be read without guessing keys one by one.
* **Synchronized Shift Controls** — pairs a `JSlider` (`0–25`, major ticks every 5) with a `JSpinner` so dragging or typing updates the active shift immediately.
* **Custom Dark Swing UI** — custom-painted rounded buttons with hover states, monospaced text areas with word wrap, a live status bar, one-click **Copy Output**, and **Clear**.
* **Built-In `How to Use` Guide (`HowToUseDialog`)** — a separate non-modal dialog window explaining Caesar cipher mechanics, the purpose of the shift key (`0–25`), encryption/decryption steps, and a sample brute-force challenge.

## Tech Stack

* **Language:** Java
* **GUI Framework:** Java Swing (`JFrame`, `JDialog`, `JPanel`, `JTextArea`, `JSlider`, `JSpinner`)
* **Build Tool:** Apache Maven (`pom.xml`)
* **IDE:** Apache NetBeans
* **Version Control:** Git, GitHub

## Project Structure

| Component | Responsibility |
| :--- | :--- |
| `cipher.CaesarCipher` | Core cipher engine (`transform`, `encrypt`, `decrypt`, `bruteForce`) separated from UI code for easy reuse and testing |
| `cipher.CipherStudioFrame` | Main desktop application window, layout, theme styling, shift controls, and action listeners |
| `cipher.HowToUseDialog` | Separate walkthrough dialog covering cipher concepts, shift keys, and usage instructions |

## Screenshots

* Main Caesar Cipher Studio Window *<img width="1908" height="1016" alt="Screenshot 2026-12-04 221618" src="https://github.com/user-attachments/assets/c628b4de-e80a-4a13-a1e6-8825330df9a6" />
*
* Brute-Force Candidates Output (`Shifts 01–25`) *<img width="1900" height="1002" alt="Screenshot 2026-12-04 221715" src="https://github.com/user-attachments/assets/9c800fef-4260-4bf5-b837-4d499ef12247" />
*
* `How to Use` Guide Dialog *<img width="1913" height="1007" alt="Screenshot 2026-12-04 221745" src="https://github.com/user-attachments/assets/91c14da7-a785-40d7-be2a-48abb05a908d" />
*

## How to Run in NetBeans

1. Clone the repository:
   ```bash
   git clone [https://github.com/YOUR-USERNAME/caesar-cipher-gui.git](https://github.com/YOUR-USERNAME/caesar-cipher-gui.git)
