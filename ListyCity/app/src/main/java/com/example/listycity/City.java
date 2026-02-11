// Setup copied from https://ualberta-cmput301.github.io/labs/slides/Lab_6_Instructions_F24_updated.pdf | Feb 10, 2026
package com.example.listycity;

/**
 * Class that defines a city
 */
public class City implements Comparable<City> {
    private String city;
    private String province;
    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    String getCityName(){
        return this.city;
    }
    String getProvinceName(){
        return this.province;
    }

    @Override
    public int compareTo(City o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }
}