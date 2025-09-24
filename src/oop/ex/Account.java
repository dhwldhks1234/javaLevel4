package oop.ex;

public class Account {
    int balance;


    int deposit(int amount) {
        return balance += amount;
    }

    int withdraw(int amount) {
        if(amount <= balance){
            balance -= amount;
        } else {
            System.out.println("잔액이 부족합니다");
        }
        return balance;
    }
}
