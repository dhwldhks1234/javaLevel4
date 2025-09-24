package poly.sort;

public class BubbleSort implements Sort {
    @Override
    public void ascending(int[] nums) {
        System.out.println("BubbleSort ascending");
    }

    @Override
    public void descending(int[] nums) {
        System.out.println("BubbleSort descending");
    }

    @Override
    public void description() {
        System.out.println("숫자를 정렬하는 알고리즘 입니다.");
    }
}
