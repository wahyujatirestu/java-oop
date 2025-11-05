package com.mandiri.oop;

import com.mandiri.oop.constant.Constant;

public class ExampleError {
    public void testArray(){
//        try {
//            int[] arr = {1,2,3,4,5};
//            for (int i = 0; i <= arr.length ; i++) {
//                System.out.println(arr[i]);
//            }
//        } catch (ArrayIndexOutOfBoundsException e){
//            e.printStackTrace();
//        }
        int[] arr = {1,2,3,4,5};
        for (int i = 0; i <= arr.length ; i++) {
            System.out.println(arr[i]);
        }
    }

    public void exampleThrow() throws IllegalArgumentException{
        System.out.println("test");
        throw new IllegalArgumentException(Constant.EXCEPTION_MESSAGE);
    }
}
