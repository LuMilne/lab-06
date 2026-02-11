// Setup copied from https://ualberta-cmput301.github.io/labs/slides/Lab_6_Instructions_F24_updated.pdf | Feb 10, 2026
package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Class that contains a list of City objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * Adds provided city to the list if it does not already exist
     * @param city
     * This is a candidate city
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException("City " + city.getCityName() + " already exists in Citylist");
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
    // The following methods are added personally
    /**
     * Deletes a city if it exists in the list
     * @param city
     * This is the target city
     */
    public void delete(City city) {
        boolean check = false;
        for (int i = 0; i < cities.size(); i++) {
            if(cities.get(i).getProvinceName() == city.getProvinceName() && cities.get(i).getCityName() == city.getCityName()) {
                check = true;
            }
        }
        if(/*!cities.contains(city)*/!check) {
            throw new IllegalArgumentException("City " + city.getCityName() + " does not exist and cannot be deleted");
        }
        cities.remove(city);
    }
    /**
     * Checks if a given city exists in the list and returns the result
     * @param city
     * This is the target city
     * @return
     * This states whether or not the city exists in the list
     */
    public boolean hasCity(City city) {
        boolean check = false;
        for (int i = 0; i < cities.size(); i++) {
            if(cities.get(i).getProvinceName() == city.getProvinceName() && cities.get(i).getCityName() == city.getCityName()) {
                check = true;
            }
        }
        return check;
    }

    /**
     * Counts how many cities are in the list and returns the result
     * @return
     * This is the number of cities in the list
     */
    public int countCities() {
        return cities.size();
    }
}
