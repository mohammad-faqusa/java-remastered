## 110 Polymorphism Foundations, Part 1: Introducing Movie Subclasses for Runtime Varia


### polymorephism example 

```mermaid

classDiagram
    class Movie {
        
        title:String
        watchMovie() 
    }
    
    class Adventure 
    class Comedy 
    class ScienceFiction 
    
    Movie <|-- Adventure
    Movie <|-- Comedy
    Movie <|-- ScienceFiction
```