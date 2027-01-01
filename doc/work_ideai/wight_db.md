```mermaid
    graph TD
    A(["argue(db_wrong,db_wigth)"])

    A --> B

    B["load sql(db_wrong) as x
    load sql(db_wigth) as y"]

    C[join x and y;get the most high rank qustion type and return]
    B--> C
```
___