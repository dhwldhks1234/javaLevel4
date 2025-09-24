package extends1.super1;

public class Child extends Parent {
    public String value = "child";

    @Override
    public void hello() {
        System.out.println("Child.hello");
    }

    public void call() {
        System.out.println("this value = " + this.value); // this는 생략 가능
        System.out.println("super value = " + super.value);
        System.out.println("value = " + value);

        this.hello(); // this는 생략 가능
        super.hello();
        hello();
    }
}
