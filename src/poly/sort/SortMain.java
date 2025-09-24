package poly.sort;

import java.util.Scanner;

public class SortMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BubbleSort bsort = new BubbleSort();
        HeapSort hsort = new HeapSort();
        QuickSort qsort = new QuickSort();



        int[] nums = new int[5];

        System.out.println("정렬 방식을 선택하세요.");
        System.out.println("[1] : BubbleSort");
        System.out.println("[2] : HeapSort");
        System.out.println("[3] : QuickSort");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                selectedSort(bsort, nums);
                System.out.println("BubbleSort 입니다.");
                break;
            case 2:
                selectedSort(hsort, nums);
                System.out.println("HeapSort 입니다.");
                break;
            case 3:
                selectedSort(qsort, nums);
                System.out.println("QuickSort 입니다.");
                break;
        }



    }


    private static void selectedSort(Sort sort,int[] nums) {
        sort.ascending(nums);
        sort.descending(nums);
        sort.description();
    }
}