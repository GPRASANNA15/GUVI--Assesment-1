package code;

public class pattern {
    public static void main(String args[]) {
        int i, j, k;
                for(i=5;i>0;i--){
                    if(i==5){
                        for(int a=1;a<=5;a++){
                            System.out.print(5);
                        }
                        System.out.println();
                        continue;
                    }
                    for(j=5;j>=i;j--){
                        System.out.print(j);
                    }
                    for(k=i;k>1;k--){
                        System.out.print(i);
                    }

                    System.out.println();
                }
            }
}

