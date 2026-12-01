<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0f2027,50:203a43,100:2c5364&height=180&section=header&text=Design%20Patterns%20in%20Java&fontSize=40&fontColor=ffffff&animation=fadeIn&fontAlignY=36&desc=Narxoz%20University%20%C2%B7%20Design%20Pattern%20Class&descAlignY=56&descSize=16" width="100%"/>

![Java](https://img.shields.io/badge/Java-23-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Patterns](https://img.shields.io/badge/GoF_patterns-20-2c5364?style=for-the-badge)

**An RPG world built one design pattern at a time.**
Every assignment adds a new system (enemies, raids, dungeons, towers, guilds) and the patterns that keep it maintainable.

</div>

---

## 📚 Assignments

| # | Assignment | Patterns | Category |
|:-:|---|---|:-:|
| 00 | [Galactic Drone Delivery](00-galactic-drone-delivery) | OOP foundations: inheritance, polymorphism, state enums | 🧱 Warm-up |
| 01 | [RPG Character & Equipment](01-factory-method-abstract-factory) | Factory Method · Abstract Factory | 🏭 Creational |
| 02 | [RPG Enemy System](02-creational-patterns-capstone) | All four creational patterns together | 🏭 Creational |
| 03 | [Battle Engine](03-singleton-adapter) | Singleton · Adapter | 🔌 Creational / Structural |
| 04 | [Raid System](04-bridge-composite) | Bridge · Composite | 🧩 Structural |
| 05 | [Dungeon Run](05-decorator-facade) | Decorator · Facade | 🧩 Structural |
| 06 | [Grand Arena Tournament](06-chain-of-responsibility-command) | Chain of Responsibility · Command | 🎭 Behavioral |
| 07 | [The Cursed Dungeon](07-strategy-observer) | Strategy · Observer | 🎭 Behavioral |
| 08 | [The Haunted Tower](08-state-template-method) | State · Template Method | 🎭 Behavioral |
| 09 | [Chronomancer's Vault](09-visitor-memento) | Visitor · Memento | 🎭 Behavioral |
| 10 | [The Adventurers' Guild](10-iterator-mediator) | Iterator · Mediator | 🎭 Behavioral |

🎮 **Final project:** [JumpHooper](https://github.com/digitalvanhess/JumpHooper), an endless vertical platformer in Java + libGDX built by our team.

## 🗂 Structure

Each folder is a self-contained project with its own README describing the task, and its `src/` with the solution. Assignment folders were merged from their original repositories with **full commit history preserved**:

```bash
git log -- 07-strategy-observer   # history of a single assignment
```

## ▶️ Running an assignment

Open any assignment folder in IntelliJ IDEA and run its `Main` class. Or compile it from the command line:

```bash
cd 07-strategy-observer
javac -d out $(find . -name "*.java")
```

<div align="center">
<img src="https://capsule-render.vercel.app/api?type=waving&color=0:2c5364,50:203a43,100:0f2027&height=100&section=footer" width="100%"/>
</div>
