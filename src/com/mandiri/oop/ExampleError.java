package com.mandiri.oop;

public class ExampleError {
    public void testArray(){
        try {
            int[] arr = {1,2,3,4,5};
            for (int i = 0; i <= arr.length ; i++) {
                System.out.println(arr[i]);
            }
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
    }
}
