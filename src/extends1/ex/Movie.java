package extends1.ex;

public class Movie extends Item{
    private String director = "감독1";
    private String actor = "배우1";

    public Movie(String name, int price, String actor, String director) {
        item(name, price);
        this.actor = actor;
        this.director = director;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("- 감독:" + director + ", 배우:" + actor);
    }
}
