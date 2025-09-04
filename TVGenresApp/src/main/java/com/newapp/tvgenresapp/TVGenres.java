package tvgenresapp;

import java.util.ArrayList;
import java.util.List;

public class TVGenres {
    // Array storage (for tests)
    TVSeries[] seriesArray;
    int count;

    // Constructor with capacity
    public TVGenres(int capacity) {
        seriesArray = new TVSeries[capacity];
        count = 0;
    }

    // Add series to array if space allows
    public void addSeries(TVSeries series) {
        if (count < seriesArray.length) {
            seriesArray[count] = series;
            count++;
        } else {
            System.out.println("Capacity reached. Cannot add: " + series.getTitle());
        }
    }

    // Runner method
    public static void main(String[] args) {
        List<TVSeries> seriesList = new ArrayList<>();

        seriesList.add(new RomanceSeries("Bridgerton", 3, 24, 8.1));
        seriesList.add(new AnimationSeries("Avatar: The Last Airbender", 3, 61, 9.2));
        seriesList.add(new RomanceSeries("The Notebook Series", 1, 10, 7.8));
        seriesList.add(new AnimationSeries("Demon Slayer", 4, 55, 8.7));

        System.out.println("Available TV Series:");
        for (TVSeries s : seriesList) {
            System.out.println(
                s.getTitle() + " | Genre: " + s.getGenre() +
                " | Seasons: " + s.getSeasons() +
                " | Episodes: " + s.getEpisodes() +
                " | Rating: " + s.getRating()
            );
        }
    }
}
