## 164 Interface Challenge (Part 1): Creating Mappable Classes & GeoJSON-Like Output

mappable interface
- three methods 
  - return label (how the item will be described on the map) 
  - geometry type (point or line) 
  - icon type (some times called a map marker ) 
- JSON_PROPERTY 
  - properties{%s} 
- default method : toJSON() 
- static method , take mappable instance as an argument, print out the properties of eahc mappable 

- class building 
  - point : geometry 
  - line 
  - 