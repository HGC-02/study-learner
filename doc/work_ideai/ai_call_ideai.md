<!--use a better app to read md MAN don't use the normal ide use md file reader -->

---
```mermaid
    graph TD
    A(["@Composable" 
    Get the path of GGUF and prompt]) --> B("x = load ai by path(path of GGUF)")
    B --> C
    C{"send to x(prompt)" }
    C -->|have return| D([Return])
    C -->|no return or return null| E([return error])
```
---

- at dependencies:
    >implementation("io.github.ljcamargo:llamacpp-kotlin:0.5.3")

