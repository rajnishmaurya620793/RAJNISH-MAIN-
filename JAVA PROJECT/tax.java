
    import java.util.Scanner;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your amount in bank : ");
        double amount = sc.nextDouble();

        if ((amount>=250000) && (amount<500000 )) {
            double tax = (amount*5)/100 ;
            System.out.println("tax at your amount " +tax);   
        }

        else if ((amount>=500000) && (amount<1000000 )){
            double tax = (amount*20)/100 ;
            System.out.println("tax at your amount " +tax);   
        }

        else if (amount>=1000000 ){
            double tax = (amount*30)/100 ;
            System.out.println("tax at your amount " +tax);   
        }

        else {
            System.out.println("No any tax at your amount ");
        }
 
        

       

    
}