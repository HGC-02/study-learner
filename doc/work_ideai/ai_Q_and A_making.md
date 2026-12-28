```mermaid
    graph TD
    a(func var : db_contex = 'no found')
    A([user input,db]) -->
    B{ have db?}
    B --> |yes| c(get db and save it as var db)
    B --> |no| d["call_ai(propmt,db_contex)"]
    c --> d
    d -->|get ai respon| e(return answer)
```
___

todo(29/12):  
>find out the propmt for this func  
>sak teamate should we focus on MCQ only