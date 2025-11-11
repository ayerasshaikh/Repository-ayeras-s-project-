public class Cinema01{
    public static void main (String [] args ){
       String[][] audience = new String [4][2];
          audience [0][0]="Amin ";
          audience [0][1]="Bena ";
          audience [1][0]="Candra";
          audience [1][1]="Dela";
          audience [2][0]="Eka";
          audience [2][1]="Farhan";
          audience [3][0]="Gisel ";
          audience [3][1]="Hana";


          System.out.printf("%s \t %s\n", audience[0][0], audience [0][1]);
          System.out.printf("%s \t %s\n", audience[1][0], audience [1][1]);
          System.out.printf("%s \t %s\n", audience[2][0], audience [2][1]);
          System.out.printf("%s \t %s\n", audience[3][0], audience [3][1]);


          System.out.println(audience.length);
          System.out.println(audience[0].length);
          System.out.println(audience[1].length);
          System.out.println(audience[2].length);
          System.out.println(audience[3].length);

          System.out.println(audience.length);
          for (int i = 0; i < audience.length; i++){
              System.out.println("No of column in row  " + ( i +1)+ ":"+audience[i].length);
        
          }
          for (String[]rowAudience : audience){
             System.out.println("Length of row: "+ rowAudience.length);

             /*Question 08 :In your opinion, what are the advantages and disadvantages of foreach loop compared
             to for loop? 
             Answer: 
             
             Question 09: What is the max row index for the audience array?
             Answer: 3 
             
             Question 10:What is the max column index for the audience array? 
             Answer: 1*/
         
         System.out.println("Audience in the row 3:");
         for(int i = 0; i< audience [2].length;i++) {
            System.out.println(audience[2][i]);
         }   

         System.out.println("Audience in the row 3: ");
         for (String i : audience[2]){
            System.out.println(i);
         }

}
}
          
}
