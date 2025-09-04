package tvgenresapp;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class TVGenresTest {
    private TVGenres manager;
    private RomanceSeries romance1;
    private AnimationSeries animation1;

    @Before
    public void setUp() {
        manager = new TVGenres(5);
        romance1 = new RomanceSeries("Bridgerton", 2, 16, 9.0);
        animation1 = new AnimationSeries("Avatar: The Last Airbender", 3, 61, 10);
    }

    @Test
    public void testAddSeries() {
        manager.addSeries(romance1);
        manager.addSeries(animation1);

        assertEquals("Bridgerton", manager.seriesArray[0].getTitle());
        assertEquals("Avatar: The Last Airbender", manager.seriesArray[1].getTitle());
    }

    @Test
    public void testSeriesCount() {
        manager.addSeries(romance1);
        manager.addSeries(animation1);

        assertEquals(2, manager.count);
    }

    @Test
    public void testSeriesTypes() {
        manager.addSeries(romance1);
        manager.addSeries(animation1);

        assertTrue(manager.seriesArray[0] instanceof RomanceSeries);
        assertTrue(manager.seriesArray[1] instanceof AnimationSeries);
    }

    @Test
    public void testAddSeriesBeyondCapacity() {
        manager.addSeries(romance1);
        manager.addSeries(animation1);
        manager.addSeries(new RomanceSeries("Outlander", 5, 50, 8.5));
        manager.addSeries(new AnimationSeries("Rick and Morty", 6, 61, 9));
        manager.addSeries(new RomanceSeries("Love, Death & Robots", 3, 18, 8.8));
        manager.addSeries(new AnimationSeries("The Simpsons", 32, 700, 7));

        assertEquals(5, manager.count);
    }
}
