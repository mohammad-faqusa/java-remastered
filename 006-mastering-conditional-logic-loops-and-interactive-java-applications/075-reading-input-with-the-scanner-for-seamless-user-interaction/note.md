## 075 Reading Input With The Scanner For Seamless User Interaction


```jshelllanguage

    public static String getInputFromScanner(int currentYear) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Hi, What is your name? ");
        String name = sc.nextLine();
        System.out.println("Hi " + name + ", nice to meet you ");

        
        boolean validDOB = false; 
        
        int age = 0 ; 
        
        do {
            System.out.println("what is your date of birth");
            String userDateOfBirth = sc.nextLine();
            age = checkData(currentYear, sc.nextLine()); 
            
            validDOB = age < 0 ? false : true; 

        } while(!validDOB); 

        
        return "you are " + age + " years old";
    }
    
    public static int checkData(int currentYear, String dataOfBirth) {
         itn dob = Integer.parseInt(dateOfBirth); 
         int minimumYear = currentYear - 125; 
          
         if ((dob < minimumYear) || (dob > currentYear)) {
             return -1; 
         }
         
         return (currentYear - dob); 
    }

```