package collection.array.exam;

import java.util.ArrayList;
import java.util.Scanner;

public class _03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr1 = new int[n];
        int[] arr2 = new int[n];

        for(int i=0; i<n; i++) {
            arr1[i] = sc.nextInt();
        }

        for(int j=0; j<n; j++) {
            arr2[j] = sc.nextInt();
        }

        for(char a : solution(arr1, arr2).toCharArray()) {
            System.out.println(a);
        }
    }

    private static String solution(int[] arr1, int[] arr2) {
        String answer = "";


        for(int i=0; i< arr1.length; i++) {
            if(arr1[i]==1 && arr2[i]==3) {
                answer += "A";
            } else if (arr1[i]==2 && arr2[i]==1) {
                answer += "A";
            } else if (arr1[i]==3 && arr2[i]==2) {
                answer += "A";
            } else if (arr1[i]==arr2[i]) {
                answer += "D";
            } else {
                answer += "B";
            }
        }
        return answer;
        }
    }
/*
가위 바위 보
A, B 두 사람이 가위 바위 보 게임을 한다.
총 N번의 게임을 하며 A가 이기면 A를 출력하고, B가 이기면 B를 출력한다. 비길 경우에는 D를 출력한다.
가위, 바위, 보의 정보는 1:가위, 2:바위, 3:보로 정한다.

두 사람이 각 회의 가위, 바위, 보 정보가 주어지면 각 회를 누가 이겼는지 출력하는 프로그램을 작성하세요.

5
2 3 3 1 3
1 1 2 2 3

A
B
A
B
D
 */
