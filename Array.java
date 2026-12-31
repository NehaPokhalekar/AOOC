import java.util.Scanner;
public class Array{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int arr1[][]=new int[3][3];
        int arr2[][]=new int[3][3];
        int arr3[][]=new int[3][3];
        System.out.println("Enter elements for first array");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr1[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter elements for second array");
        for(int i=0;i<3;i++){   
            for(int j=0;j<3;j++){
                    arr2[i][j]=sc.nextInt();
                }
            }
        System.out.println("Sum of two arrays is:");
        for(int i=0;i<3;i++){   
            for(int j=0;j<3;j++){
                    arr3[i][j]=arr1[i][j]+arr2[i][j];
                    System.out.print(arr3[i][j]+" ");
                }
                System.out.println();
            }

        System.out.println("Difference of two arrays is:");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr3[i][j]=arr1[i][j]-arr2[i][j];
                System.out.print(arr3[i][j]+" ");
            }
            System.out.println();
        }
         System.out.println("Multiplication of two arrays is:");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr3[i][j]=arr1[i][j]*arr2[i][j];
                System.out.print(arr3[i][j]+" ");
            }
            System.out.println();
        }
         System.out.println("Division of two arrays is:");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr3[i][j]=arr1[i][j]/arr2[i][j];
                System.out.print(arr3[i][j]+" ");
            }
            System.out.println();
        }
    }
}