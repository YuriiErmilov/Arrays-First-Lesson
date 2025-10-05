import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");

        // 1 task
        System.out.println("1 Task");
        int [] firstArray = new int [] {1,2,3};
        double [] secondArray = new double[]{1.57,7.654,9.986};
        int[] thirdArray = {1,2,3,98,100,5,138};

        // 2 task
        System.out.println("2 Task");

        for(int i = 0; i < firstArray.length; i++){
            System.out.print(firstArray[i] + ",");
        }
        System.out.println("");

        System.out.print(Arrays.toString(secondArray));

        System.out.println(Arrays.toString(thirdArray));

        // 3 task
        System.out.println("3 Task");
        System.out.println("");
        for(int i = firstArray.length - 1; i >= 0; i--){
            System.out.print(firstArray[i] + ",");
        }
        System.out.println("");
        for(int i = secondArray.length - 1; i >= 0; i--){
            System.out.print(secondArray[i] + ",");
        }
        System.out.println("");
        for(int i = thirdArray.length - 1; i >= 0; i--){
            System.out.print(thirdArray[i] + ",");
        }

        System.out.println("");
        // 4 task
        System.out.println("4 Task");

        for(int i = 0; i < firstArray.length; i++){
            if(firstArray[i] % 2 == 1){
                firstArray[i] += 1;
            }
            System.out.println(Arrays.toString(firstArray));;
        }

    }
}