## 113 Runtime Type Inspection: Mastering instanceof and Pattern Matching in Java

### we can  determine the runtime type of an object is several ways

```jshelllanguage

    Object comedy = Movie.getMovie("C", "Airplane");

    Object unkownObject = Movie.getMovie("C", "Airplane");
    if (unkownObject.getClass().getSimpleName() == "Comedy") {
        Comedy c = (Comedy) unkownObject;
        c.watchMovie();
    }
        
```


