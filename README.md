# Inventory Management System

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Build](https://img.shields.io/badge/Build-VS%20Code%20%2F%20javac-007ACC?logo=visualstudiocode&logoColor=white)](https://code.visualstudio.com/docs/languages/java)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

A terminal-based electronics inventory system that demonstrates the practical application of core OOP principles — inheritance hierarchies, interface contracts, abstract base classes, and polymorphic behaviour — through a real CLI workflow for managing laptop and phone stock.

The architecture is deliberately layered: a `Spec` interface defines device classification contracts, an `Inventory` base class owns all shared product state, and `Laptop`/`Phone` extend it with category-specific fields. A separate `Display` abstract class handles all file I/O, keeping persistence completely decoupled from the product model. Add, edit, validate, persist — each concern lives in exactly one place.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java (JDK 17+) |
| I/O | `java.io` — `PrintWriter`, `FileReader`, `Scanner` with custom delimiters |
| Collections | `java.util.ArrayList` for in-memory product lists |
| Build | `javac` / VS Code Java Extension Pack |
| Persistence | Pipe-delimited flat files (`Laptop.txt`, `Phone.txt`, `Inventory.txt`) |

---

## Key Features

**Typed Product Hierarchy with Interface Contracts**
`Laptop` and `Phone` both extend `Inventory` and implement the `Spec` interface, which enforces `HighSpec()` and `LowSpec()` classification methods. Adding a new product category means extending `Inventory` and implementing `Spec` — nothing else changes.

**Inline Edit-Before-Save Flow**
After entering a product, the user is prompted to review and optionally edit all fields before the record is written to disk. Only the final, confirmed state is persisted — no partially-written records.

**Input Validation with Graceful Recovery**
Numeric fields (`price`, `count`) are wrapped in `try/catch (InputMismatchException)` blocks. Bad input clears the scanner buffer and re-prompts the same field without crashing or skipping to the next record.

**Pipe-Delimited File Persistence**
Records are written as `|`-delimited lines and parsed back using `Scanner.useDelimiter("[|]")`. The `Display` abstract class owns both the write (`UpdateInventory`) and the read (`DisplayInventory`) paths, so the console and file views are always in sync.

**Unified Inventory Report**
After all products are entered, `UpdateInventory()` merges both flat files into a single formatted `Inventory.txt` report with section headers, which `DisplayInventory()` streams to stdout character-by-character using `FileReader`.

---

## Demo

> Run locally via terminal — no external dependencies required.

| Flow | Preview |
|---|---|
| Add a Laptop | ![CLI prompts for Brand, Model, Processor, GPU, Price, Quantity with inline edit option](docs/demo-add-laptop.gif) |
| Add a Phone | ![CLI prompts for Brand, Model, Chipset, Price, Quantity with validation on bad numeric input](docs/demo-add-phone.gif) |
| Inventory Report | ![Formatted Inventory.txt printed to console with Laptop and Phone sections](docs/demo-report.gif) |
| Store Menu | ![Welcome screen with proceed/exit prompt and product category selection](docs/demo-menu.gif) |

---

## Project Structure

```
Assignment/
├── src/
│   ├── App.java              # Entry point — wires AddInventory and UserInterface
│   ├── Inventory.java        # Base class: Brand, Model, price, count, availability()
│   ├── Laptop.java           # Extends Inventory + implements Spec (Processor, GPU)
│   ├── Phone.java            # Extends Inventory + implements Spec (Chipset)
│   ├── Spec.java             # Interface: HighSpec() / LowSpec() contract
│   ├── Display.java          # Abstract class: file read/write, parse pipeline
│   ├── AddInventory.java     # Extends Display: CLI add/edit loop, file flush
│   └── UserInterface.java    # Welcome screen and main menu
├── bin/                      # Compiled .class files (git-ignored)
├── Laptop.txt                # Runtime output — laptop records (pipe-delimited)
├── Phone.txt                 # Runtime output — phone records (pipe-delimited)
├── Inventory.txt             # Runtime output — merged formatted report
└── README.md
```

---

## Setup & Installation

### Prerequisites

- JDK 17 or later ([download](https://adoptium.net/))
- A terminal, or VS Code with the [Java Extension Pack](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)

### Steps

1. **Clone the repository**
   ```bash
   git clone <repo-url>
   cd Assignment
   ```

2. **Compile**

   **From terminal:**
   ```bash
   javac -d bin src/*.java
   ```

   **From VS Code:**
   Open the `Assignment` folder — the Java extension detects `src/` automatically. Press **F5** or use *Run Java* to compile and run.

3. **Run**
   ```bash
   java -cp bin App
   ```

4. **Use the CLI**
   - Enter `1` to add a Laptop, `2` to add a Phone, `3` to return to the main menu
   - After all products are entered, the inventory report is written to `Inventory.txt` and printed to console
   - The store menu appears at the end — enter `1` to browse product categories or `0` to exit

> Output files (`Laptop.txt`, `Phone.txt`, `Inventory.txt`) are created in the directory where you run the `java` command — typically the project root.

---

## Technical Highlights

### 1. Decoupled Persistence via Abstract Class Inheritance

Rather than embedding file I/O inside the product classes or the main method, all persistence logic lives in `Display` — an abstract class that `AddInventory` extends. `Display.UpdateInventory()` reads both flat files using a `Scanner` with a pipe delimiter, calls `parseLaptop()`/`parsePhone()` to tokenize and format each record, and writes the merged output to `Inventory.txt`. `AddInventory` can then call `UpdateInventory()` and `DisplayInventory()` as inherited methods without knowing anything about how the files are structured.

This means the data model (`Inventory`, `Laptop`, `Phone`) has zero file-system dependencies. Swapping the persistence layer — say, to a database or JSON — would only require changing `Display`, not touching any product class.

### 2. Scanner Delimiter Chaining for Structured Parsing

The pipe-delimited format creates a parsing challenge: `Scanner.nextLine()` reads a full record, but `Scanner.useDelimiter("[|]")` on that line then tokenizes it field-by-field without splitting on whitespace inside product names. Both delimiters are active simultaneously — a line-level scanner for the outer loop and a field-level scanner inside `parseLaptop()`/`parsePhone()`. This avoids a `String.split()` approach that would break on product names or GPUs containing special characters, and keeps the parsing logic self-contained in two single-responsibility methods.

---

## Known Limitations

- **Runtime-only lists** — `LaptopList` and `PhoneList` are local to `AddProduct()`. Existing records in the `.txt` files are overwritten each session rather than appended. A subsequent run starts fresh.
- **No deletion or search** — The current CLI supports add and edit only. Removing a record requires manually editing the flat file.
- **Single-session scanner** — A new `Scanner(System.in)` is created inside the `UserInterface` loop; the outer scanner in `AddProduct()` is not closed before exit, which may generate resource warnings on some JDK versions.
- **No unit tests** — Validation and parsing logic are tested only through manual CLI runs.

---

## Contributing

Bug reports and improvements are welcome. Open an issue first to discuss any non-trivial change before submitting a PR.

---

## License

MIT — see [LICENSE](LICENSE) for details.
