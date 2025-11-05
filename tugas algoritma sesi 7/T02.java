public class T02 {
    public static void main (String[]args){

        for (int i =0; i<3; i++){
            for(int j= 0; j<8;j++){
                if((i+j)%2== 0){
                    System.out.print("A");
                }else{
                    System.out.print("B");
                }
            }
            System.out.println();
        }
        System.out.println();
        
        for(int i=0;i<6; i++){
            for(int j=0;j<6;j++){
                if (j<=i){
                    System.out.print("X");
                }else{
                    System.out.print("_");
                }
            }
            System.out.println();
        }
    }
}
