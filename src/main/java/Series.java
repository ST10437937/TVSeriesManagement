package com.newapp.tvseriesmanagement;

import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // Menu
    public void displayMenu() {
        while (true) {
            System.out.println("\nLATEST SERIES - 2025");
            System.out.println("*******************************************");
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025.");
            System.out.println("(6) Exit Application.");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    captureSeries();
                    break;
                case "2":
                    searchSeries();
                    break;
                case "3":
                    updateSeries();
                    break;
                case "4":
                    deleteSeries();
                    break;
                case "5":
                    printSeriesReport();
                    break;
                case "6":
                    exitApplication();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // 1. Create a new series
    public void captureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("************************");

        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            if (validateAge(age)) break;
            System.out.println(" You have entered an incorrect  age! Please re-enter.");
        }

        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();

        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println(" Series processed successfully!!!");
    }

    // 2. Find series
    public void searchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String id = scanner.nextLine();

        SeriesModel found = findSeriesById(id);
        if (found != null) {
            printSeriesDetails(found);
        } else {
            System.out.println("----------------------------------------");
            System.out.println("Series with Series Id: " + id + " was not found!");
            System.out.println("----------------------------------------");
        }
    }

    
    public void updateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String id = scanner.nextLine();

        SeriesModel found = findSeriesById(id);
        if (found == null) {
            System.out.println("❌ Series not found!");
            return;
        }

        System.out.print("Enter the new series name: ");
        found.seriesName = scanner.nextLine();

        String age;
        while (true) {
            System.out.print("Enter the new age restriction: ");
            age = scanner.nextLine();
            if (validateAge(age)) {
                found.seriesAge = age;
                break;
            }
            System.out.println(" You have entered an incorrect series age! Please re-enter.");
        }

        System.out.print("Enter the new number of episodes: ");
        found.seriesNumberOfEpisodes = scanner.nextLine();

        System.out.println(" Series updated successfully!");
    }

    //  Delete series
    public void deleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String id = scanner.nextLine();

        SeriesModel found = findSeriesById(id);
        if (found == null) {
            System.out.println("❌ Series not found!");
            return;
        }

        System.out.print("Are you sure you want to delete series " + id + "? (y/n): ");
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("y")) {
            seriesList.remove(found);
            System.out.println(" Series with Series Id: " + id + " WAS deleted!");
        } else {
            System.out.println(" Delete cancelled.");
        }
    }

    //  Print report
    public void printSeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println(" No series captured yet.");
            return;
        }

        int counter = 1;
        for (SeriesModel s : seriesList) {
            System.out.println("\nSeries " + counter);
            System.out.println("----------------------------------------");
            printSeriesDetails(s);
            counter++;
        }
    }

    //  Exit
    public void exitApplication() {
        System.out.println(" Exiting application. Goodbye!");
    }

    // age validation
    public boolean validateAge(String ageInput) {
        try {
            int age = Integer.parseInt(ageInput);
            return age >= 2 && age <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    
    public SeriesModel findSeriesById(String id) {
        for (SeriesModel s : seriesList) {
            if (s.seriesId.equals(id)) return s;
        }
        return null;
    }

    
    private void printSeriesDetails(SeriesModel s) {
        System.out.println("SERIES ID: " + s.seriesId);
        System.out.println("SERIES NAME: " + s.seriesName);
        System.out.println("SERIES AGE RESTRICTION: " + s.seriesAge);
        System.out.println("NUMBER OF EPISODES: " + s.seriesNumberOfEpisodes);
        System.out.println("----------------------------------------");
    }

    
    public ArrayList<SeriesModel> getSeriesList() {
        return seriesList;
    }
    public int getSeriesCount() {
        return seriesList.size();
    }
}
