import java.util.Scanner ;
public class percentage {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter the mark of maths : ");
    float maths = sc.nextFloat(); 

    System.out.print("Enter the mark of hindi : ");
    float hindi = sc.nextFloat(); 

    System.out.print("Enter the mark of science : ");
    float science = sc.nextFloat(); 

    System.out.print("Enter the mark of sst : ");
    float sst = sc.nextFloat(); 

    System.out.print("Enter the mark of english : ");
    float english = sc.nextFloat(); 

    float sum = maths+hindi+science+sst+english ;
    float percentage = (sum*100)/500;

    System.out.println("pecentage of whole subject : " +percentage +"%");
    

    }
}
