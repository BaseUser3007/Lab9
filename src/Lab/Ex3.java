package Lab;

import java.util.Scanner;

public class Ex3 {
    static Scanner in = new Scanner(System.in);

    static void main(String[] args) {
        System.out.println("Введи колличество эллеметов в массиве");
        int length = in.nextInt();
        System.out.println("Введи эллеметы");
        int[] result = WriteArray(length);
        ReadArray(result);
    }

    static int[] WriteArray(int length){
        int[] tempArray = new int[length];
        Next(tempArray, length, true);
        return tempArray;
    }
    static void ReadArray(int[] array){
        Next(array, array.length, false);
    }

    private static void Next(int[] tempArray, int count, boolean isWrite) {
        if(count == 0)
            return;
        int pos = tempArray.length - count;
        if(isWrite == true)
            tempArray[pos] = in.nextInt();
        else
            System.out.print(tempArray[pos] + " ");
        Next(tempArray,count - 1, isWrite);
    }
}