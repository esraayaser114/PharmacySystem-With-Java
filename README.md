<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:2ECC71,50:27AE60,100:145A32&height=190&section=header&text=Pharmacy%20Management%20System&fontSize=42&fontColor=ffffff&fontAlignY=38&desc=Java%20%E2%80%A2%20Swing%20%E2%80%A2%20JTable%20%E2%80%A2%20File%20Storage&descAlignY=58&descSize=17" width="100%" alt="Pharmacy Management System" />

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=700&size=24&pause=800&color=2ECC71&center=true&vCenter=true&width=620&lines=A+simple+desktop+app+for+a+pharmacy;Add+%E2%80%A2+Edit+%E2%80%A2+Delete+%E2%80%A2+Search+%E2%80%A2+Sell;Everything+saved+automatically+to+a+file;Built+with+pure+Java+and+Swing" alt="typing" />

<br>

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-4B8BBE?style=for-the-badge)
![OOP](https://img.shields.io/badge/OOP-Classes%20%26%20Objects-9B59B6?style=for-the-badge)
![Storage](https://img.shields.io/badge/Storage-Text%20File-16A085?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Working-2ECC71?style=for-the-badge)

</div>

---

<div align="center">

### 🏥 What is this?

A desktop application that helps a pharmacist keep track of medicines, stock and sales
instead of writing everything down on paper. It runs on plain Java with a Swing interface,
saves its data to a text file, and needs no database and no external library.

</div>

---

## 📚 Table of Contents

- [✨ Features](#-features)
- [📸 Screenshot](#-screenshot)
- [🧠 How it works](#-how-it-works)
- [🚀 Getting started](#-getting-started)
- [📂 Project structure](#-project-structure)
- [🎨 Built with](#-built-with)

---

## ✨ Features

<div align="center">

| | Feature | Description |
|:---:|:---:|:---|
| ➕ | **Add** | Register a medicine with its name, price, quantity and expiry date |
| ✏️ | **Edit** | Pick a medicine from the table and update its details |
| 🗑️ | **Delete** | Remove a medicine, with a confirmation dialog first |
| 🔍 | **Search** | Search by name and highlight the matching row automatically |
| 💰 | **Sell** | Decrease the stock by one, and refuse the sale when the quantity is zero |
| 💾 | **Auto save** | Every change is written to `medicines.txt` and loaded again on the next run |
| 🧹 | **Clear** | Empty all the input fields and get ready for a new entry |

</div>

---

## 📸 Screenshot

<div align="center">

<img src="images/screenshot.png" alt="Pharmacy Management System Screenshot" width="820">

*A demo video is included in the project folder: `images/demo.mp4`*

</div>

---

## 🧠 How it works

```text
PharmacySystem (JFrame)
│
├── JTextField  x4        name, price, quantity, expiry
├── DefaultTableModel     holds the rows shown in the table
├── JTable                displays the medicines, read-only cells
├── JButton     x6        Add, Edit, Delete, Search, Sell, Clear
│
├── addMedicine()         validates the input, then adds a row
├── editMedicine()        writes the edited values back into the selected row
├── deleteMedicine()      asks for confirmation, then removes the row
├── searchMedicine()      linear search, case-insensitive, selects the row
├── sellMedicine()        quantity - 1, refuses when the quantity is 0
├── saveToFile()          writes every row to medicines.txt (tab separated)
└── loadFromFile()        reads medicines.txt back into the table on startup
```

<div align="center">

| 🧩 Piece | 🎯 Job |
|:---|:---|
| `JFrame` | the main window of the program |
| `DefaultTableModel` | keeps the data, and the table only displays it |
| `JTable` | shows the medicines in rows and columns |
| `ActionListener` | connects every button to its method |
| `try-with-resources` | closes the file automatically, even if something fails |

</div>

The whole program is one class, `PharmacySystem`, which extends `JFrame`.
Every operation that changes the model calls `saveToFile()` right after it,
so the screen and the file always match.

---

## 🚀 Getting started

**1. Compile**

```bash
javac -encoding UTF-8 PharmacySystem.java
```

**2. Run**

```bash
java PharmacySystem
```

<div align="center">

| ✅ Requirement | 📋 Details |
|:---|:---|
| JDK | 8 or newer |
| Database | not needed |
| External library | not needed |

</div>

> 💡 If you use VS Code, install the **Extension Pack for Java** and press **Run** above the `main` method.

---

## 📂 Project structure

```text
📁 java-project
├── 📄 PharmacySystem.java     the full source code
├── 📄 medicines.txt           created automatically when you add the first medicine
├── 📄 README.md               this file
└── 📁 images
    ├── 🖼️ screenshot.png      a screenshot of the running program
    └── 🎬 demo.mp4            a short demo of add / sell / search
```

> ℹ️ `medicines.txt` is created by the program itself, so you do not need to create it.

---

## 🎨 Built with

<div align="center">

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Java%20Swing-4B8BBE?style=flat-square)
![OOP](https://img.shields.io/badge/Object%20Oriented-9B59B6?style=flat-square)
![File IO](https://img.shields.io/badge/File%20I%2FO-16A085?style=flat-square)

</div>

---

<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:145A32,50:27AE60,100:2ECC71&height=120&section=footer" width="100%" alt="footer" />

**⭐ If this project helped you, give it a star! ⭐**

</div>
