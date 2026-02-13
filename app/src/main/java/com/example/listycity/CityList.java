package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     *  Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This method checks if a city is in the list.
     * @param city city to check in the list
     * @return Returns true if city is in the list, or false otherwise.
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * This method removes the city from the list if present.
     * @param city city to remove from the list
     * @throws NoSuchElementException if the city is not present in the list
     */
    public void delete(City city) {
        if (!cities.remove(city)) {
            throw new NoSuchElementException("This city is not present in the list.");
        }
    }

    /**
     * This method counts the number of cities in the list.
     * @return the number of cities in the list
     */
    public int countCities() {
        return cities.size();
    }

}
