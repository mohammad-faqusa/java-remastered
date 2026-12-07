## 201 Creating a Versatile Deck of Cards in Java: Code Setup & Best Practices

### the setup 
- Card class 
  - Suit (Club, Diamon, Heart, or Spade ) 
  - face fied : string , contining the number of the card or the face value (jack, queen , king or ace) 
  - a rank integer 
  - methdos 
    - should override toString() 
      - print card with the face value (abbreviated if a face cards) , the ASCII character of the suit, and the rank in parentheses 
      - club = 9827 
      - diamond = 9830
      - heart = 9829 
      - spade = 9824 
    - the card is displayed as for example
      - 2-the symbol of spade-(the card rank)
  - public static methods 
    - getNumericCard 
      - return instance Card based on the suit and number passed to it 
    - getFaceCard 
      - return based on suit and abbreviation 
    - getStandardDeck 
      - return list of cards , sorted as in standard deck 
    - printDeck 
      - take a description, a list of Card, and row count, return 
