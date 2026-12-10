
    import java.util.Scanner;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your pattern : ");
        String pattern = sc.nextLine();
        
        System.out.print("Enter size for pattern : ");
        int size = sc.nextInt();
        int a = size;

    for(int i=0 ;i<a ;i++){
        for(int j=0 ;j<size; j++){
            System.out.print(pattern);            
        }
        size--;
        System.out.print("\n");

    }

       

    
}