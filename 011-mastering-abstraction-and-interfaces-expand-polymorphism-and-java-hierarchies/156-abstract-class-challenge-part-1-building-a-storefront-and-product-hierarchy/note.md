## 156 Abstract Class Challenge (Part 1): Building a Storefront & Product Hierarchy

### classes 

- store 
  - list of products, list of orders 
- product for sale 
  - type , price, descripiton 
  - getSalesPrice(quantity) : quantity * price 
  - printPricedItem (quantity) 
  - show details (abstract method) 
- order item 
  - quantity , product for sale 
- 2 or 3 classes extends product for sale