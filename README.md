# The Jenin Project

This is a reimplementation of my previous [Jenin Interpreter](https://github.com/Salah-refaee/jenin-interpreter) project, this reimplementation aims to:
- make the language easier for normal people (specially starters)
- fixing some overhead issues with the AST-walking approach (this issue killed previous jenin's performance although it wa s already slow)
- adding support for arabic syntax (optional, future-plans)
> [!CAUTION]
> when i said "fixing some overhead issues with the AST-walking approach", i wasnt saying:
> - it gonna be faster
> and/or:
> - it gonna fix all AST walking problems
> i dont say that, what i meant is im going to fix *some* problems that can be partially fixed(like reducing AST nodes) and/or fully fixed(replacing the Scope chain overhead with slot-based environment system and making the scopes parse-time only)
> Read *Design Philosophy*

## Design Philosophy

Jenin follows a few simple principles:

- Keep the implementation small and understandable.
- Prefer simple designs over clever optimizations.
- Reuse the Java standard library whenever practical.
- Resolve as much work as possible during parsing instead of execution.
- Optimize architecture before micro-optimizations.

---

> [!CAUTION]
> The current implementation dont even have a parser.
> If you want to write a program, be sure you know how AST works.
> Dont worry, ill write a parser soon!

---

## Build & Usage
To build the language, simple execute:
```
bash build.sh
```
then execute:
```
java -jar target/jenin.jar <path>
#                          ^^^^^^
# something should go here when i build the parser
```

## License
this project is licensed under the MIT License.
Copyright (C) 2026 Salah Al-Refaee