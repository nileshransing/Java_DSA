package Java_DSA.Java_Online_compiler_practice_code;

public class If_else_billing_problem {
    
    public static void main(String args[]){
        
        int unit =501;
        int result;
        
        if(unit <=100){
          result=  unit*5;
            System.out.println(result);
            
        }else if( unit<=200){
            result= (100 * 5) + (unit - 100)*7;
           
            
        }else if(unit <=500){
            result = (100*5) + (100)*7 + (unit -200)*10;
           
             
        }else{
            result = (100*5) + (100*7) + (300*10) + 
            (unit -500)*15  ;
            
        }
         System.out.println(result);
    }

    
}
