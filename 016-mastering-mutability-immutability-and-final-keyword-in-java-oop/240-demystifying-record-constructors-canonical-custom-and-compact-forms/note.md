## 240 Demystifying Record Constructors: Canonical, Custom, and Compact Forms

### record constructors come in three flavors 
- the canocical, or long constructor is the implicitly generated constructor. You can explicitly declared your won, which means the implicit one won't get generated. 
  - if you delcare your own, then you must fill all fiealds 
- customr constructor 
  - it must explicitly call the canonical constructor as its first statement 
- the compat or short constructor 
  - speacial kind of constructor, used only on records
  - it is a succinct way of explicitly declaring a canonical constructor 