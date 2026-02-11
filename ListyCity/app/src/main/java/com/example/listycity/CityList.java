// Setup copied from https://ualberta-cmput301.github.io/labs/slides/Lab_6_Instructions_F24_updated.pdf | Feb 10, 2026
package com.example.listycity;

import java.util.ArrayList;
import java.util.List;

/**
 * Class that contains a list of City objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     *
     * @param city
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException("City " + city.getCityName() + " already exists in Citylist");
        }
        this.cities.add(city);
    }

    public List<City> getCities() {
        return cities;
    }
}
