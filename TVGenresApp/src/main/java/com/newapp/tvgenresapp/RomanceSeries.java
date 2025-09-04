package tvgenresapp;

public class RomanceSeries extends TVSeries {

    public RomanceSeries(String title, int seasons, int episodes, double rating) {
        super(title, seasons, episodes, rating);
    }

    @Override
    public String getGenre() {
        return "Romance";
    }
}
