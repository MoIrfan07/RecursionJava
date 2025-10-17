import java.util.Arrays;

public class Patterns {
    public static void main(String[] args) {
       P1(4, 0);
       P2(4, 0);
       int[] arr = {4, 3, 2, 1};
       BubbleSort(arr, arr.length-1, 0);
       System.out.println(Arrays.toString(arr));
       SelectionSort(arr, arr.length-1, 0, 0);
        System.out.println(Arrays.toString(arr));
    }
    static void P1(int r, int c){
        if (r == 0){
            return;
        }
        else if (r > c){
            System.out.print("* ");
            P1(r, c+1);
        } else {
            System.out.println();
            P1(r - 1, 0);
        }
    }
    static void P2(int r, int c){
        if (r == 0){
            return;
        }
        else if (r > c){
            P2(r, c+1);
            System.out.print("* ");

        } else {
            P2(r - 1, 0);
            System.out.println();

        }
    }
    static void BubbleSort(int[] arr, int r, int c){
        if (r == 0){
            return;
        }
        else if (r > c){
            if (arr[c] > arr[c + 1]){
                //swap
                int temp = arr[c];
                arr[c] = arr[c + 1];
                arr[c + 1] = temp;
            }
            BubbleSort(arr, r, c+1);

        } else {

            System.out.println();
            BubbleSort(arr, r - 1, 0);
        }
    }
    static void SelectionSort(int[] arr, int r, int c, int max){
        if (r == 0){
            return;
        }
        else if (r > c){
            if (arr[c] > arr[max]){
                SelectionSort(arr, r, c+1, c);
            } else {
                SelectionSort(arr, r, c+1, max);
            }

        } else {
            int temp = arr[max];
            arr[max] = arr[r - 1];
            arr[r - 1] = temp;
            SelectionSort(arr, r -1, 0, 0);
        }
    }
}
