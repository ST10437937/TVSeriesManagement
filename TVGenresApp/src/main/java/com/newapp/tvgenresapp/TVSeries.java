package tvgenresapp;

public abstract class TVSeries {
    private String title;
    private int seasons;
    private int episodes;
    private double rating;

    public TVSeries(String title, int seasons, int episodes, double rating) {
        this.title = title;
        this.seasons = seasons;
        this.episodes = episodes;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public int getSeasons() {
        return seasons;
    }

    public int getEpisodes() {
        return episodes;
    }

    public double getRating() {
        return rating;
    }

    public abstract String getGenre();
}
