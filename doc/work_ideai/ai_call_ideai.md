<!--use a better app to read md MAN don't use the normal ide use md file reader -->

---
```mermaid
    graph TD
    A([Get the path of GGUF and prompt]) --> B{Send to AI}
    B -->|have return| C([Return])
    B -->|no return or return null| D([return error])
```
---

- needed use:
    >io.github.ljcamargo:llamacpp-kotlin

<!--zzz-->