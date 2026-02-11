package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * This is a class that keeps track of a list of city objects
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
     * Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This checks whether a city is in the list
     * @param city
     * This is a candidate city to check
     * @return
     * Return true if city was in list
     */
    public boolean hasCity(City city) {
        if (cities.contains(city)) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * This checks whether a city is in the list and deletes it
     * @param city
     * This is a candidate city to delete
     */
    public void delete(City city) {
        if (cities.contains(city)) {
            cities.remove(city);
        } else {
            throw new NoSuchElementException();
        }
    }

    /**
     * This counts the number of cities in the list
     * @return
     * Return the number of cities in the list
     */
    public int countCities() {
        return cities.size();
    }
}



