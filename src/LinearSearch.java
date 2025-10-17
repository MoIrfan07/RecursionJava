//Find if the target is present or not
//Find the index of the target from the start and from end

import java.util.ArrayList;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 5, 6};
        System.out.println(find(arr, 5, 0));
        System.out.println(findIndex(arr, 5, 0));
        System.out.println(findIndexLast(arr, 5, arr.length-1));
        System.out.println(findAllIndex(arr, 5,0,  new ArrayList<>()));
        System.out.println(findAllIndex2(arr, 5,0));
    }
    static boolean find(int[] arr, int target, int index){
        if (index == arr.length){
            return false;
        }
        return arr[index] == target || find(arr, target, index+1);
    }
    static int findIndex(int[] arr, int target, int index){
        if (index == arr.length){
            return -1;
        } else if (arr[index] == target) {
            return index;
        } else {
            return findIndex(arr, target, index + 1);
        }
    }
    static int findIndexLast(int[] arr, int target, int index){
        if (index == -1){
            return -1;
        } else if (arr[index] == target) {
            return index;
        } else {
            return findIndexLast(arr, target, index - 1);
        }
    }
    static ArrayList<Integer> findAllIndex(int[] arr, int target, int index, ArrayList<Integer> list){
        if (index == arr.length){
            return list;
        } else if (arr[index] == target) {
            list.add(index);
        }
        return findAllIndex(arr, target, index + 1, list);

    }
    static ArrayList<Integer> findAllIndex2(int[] arr, int target, int index){
        ArrayList<Integer> list = new ArrayList<>();

        if (index == arr.length){
            return list;
        } else if (arr[index] == target) {
            list.add(index);
        }
        ArrayList<Integer> AnsBelowCalls = findAllIndex2(arr, target, index + 1);
        list.addAll(AnsBelowCalls);
        return list;
    }
}
