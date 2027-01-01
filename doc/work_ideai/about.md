```mermaid
    graph TD
    A["input:(list of qustuion)"]
    B[ai check]
    C[mark the worng qustion to db]
    D[ai comment]
    E[ai chose or a func to chose]
    A -->E
    E-->|user do it| B
    B -->|the worng qustion| C
    B -->D
```
---
use python 