package tvgenresapp;

public class AnimationSeries extends TVSeries {

    public AnimationSeries(String title, int seasons, int episodes, double rating) {
        super(title, seasons, episodes, rating);
    }

    @Override
    public String getGenre() {
        return "Animation";
    }
}
