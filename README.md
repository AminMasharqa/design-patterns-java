# Design Patterns in Java

A collection of design patterns, each implemented as a standalone Java project with a real-world example and detailed explanation.

Every pattern lives in its own folder — you can clone the whole repo or grab only the patterns you need.

---

## Patterns

| # | Pattern | Category | Project        | Status |
|---|---------|----------|----------------|--------|
| 1 | [Strategy](./strategy-pattern/) | Behavioral | Payment System | ✅ |
| 2 | Observer | Behavioral | —              | 🔜 Coming Soon |
| 3 | Factory Method | Creational | —              | 🔜 Coming Soon |
| 4 | Abstract Factory | Creational | —              | 🔜 Coming Soon |
| 5 | Singleton | Creational | —              | 🔜 Coming Soon |
| 6 | Builder | Creational | —              | 🔜 Coming Soon |
| 7 | Adapter | Structural | —              | 🔜 Coming Soon |
| 8 | Decorator | Structural | —              | 🔜 Coming Soon |
| 9 | Facade | Structural | —              | 🔜 Coming Soon |
| 10 | Command | Behavioral | —              | 🔜 Coming Soon |

---

## Getting Started

### Clone Everything

```bash
git clone https://github.com/<your-username>/design-patterns-java.git
cd design-patterns-java
```

### Clone Only One Pattern (Sparse Checkout)

If you only need a specific pattern, use Git's sparse checkout:

```bash
# 1. Clone the repo without downloading files
git clone --no-checkout https://github.com/<your-username>/design-patterns-java.git
cd design-patterns-java

# 2. Enable sparse checkout
git sparse-checkout init --cone

# 3. Pick the pattern(s) you want
git sparse-checkout set strategy-pattern

# 4. Checkout
git checkout main
```

You can add more patterns later:

```bash
git sparse-checkout add observer-pattern factory-pattern
```

---

## Requirements

- Java 21+
- Maven 3.8+
- IntelliJ IDEA (recommended)

## Project Structure

```
design-patterns-java/
├── README.md                    ← you are here
├── strategy-pattern/
│   ├── README.md                ← pattern explanation + code mapping
│   ├── pom.xml
│   └── src/main/java/library/
│       ├── Main.java
│       ├── model/
│       ├── service/
│       └── exception/
├── observer-pattern/            ← coming soon
├── factory-pattern/             ← coming soon
└── ...
```

Each pattern folder is a **self-contained Maven project** that you can open and run independently in IntelliJ.

---

## Contributing

Want to add a pattern? Follow this structure:

1. Create a folder: `<pattern-name>-pattern/`
2. Add a `pom.xml` and Maven-standard `src/main/java/` layout
3. Write a `README.md` that explains the pattern and maps it to your code
4. Update this root README table

---

## Author

**Masharqa Software House**

## License

MIT