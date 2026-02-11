// Setup copied from https://ualberta-cmput301.github.io/labs/slides/Lab_6_Instructions_F24_updated.pdf | Feb 10, 2026
package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CityListTest {
    // Creates a cityList with one city: (Edmonton, Alberta)
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton","Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        // Confirm cityList generated with one city
        assertEquals(1,cityList.getCities().size());

        City city = new City("Calgary", "Alberta");
        cityList.add(city);
        // Confirm that cityList now has 2 entries
        assertEquals(2,cityList.getCities().size());
    }

    @Test
    void testAddException() {
        CityList cityList = new CityList();
        City city = new City("Calgary", "Alberta");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    // the following methods are added personally
    @Test
    public void testDelete() {
        CityList cityList = mockCityList();
        // Check for exception
        City wrongCity = new City("Nelson", "British Columbia");
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(wrongCity);
        });
        // Check for successful case
        cityList.add(wrongCity);
        cityList.delete(wrongCity);
        assertEquals(1,cityList.getCities().size());
    }

    @Test
    public void testHasCity() {
        CityList cityList = mockCityList();
        // Check for case: false
        City wrongCity = new City("Nelson", "British Columbia");
        assertEquals(false, cityList.hasCity(wrongCity));
        // Check for case: true
        assertEquals(true,cityList.hasCity(mockCity()));
    }

    @Test
    public void testCountCities() {
        CityList cityList = mockCityList();
        assertEquals(1,cityList.countCities());
        cityList.add(new City("Nelson", "British Columbia"));
        assertEquals(2,cityList.countCities());
    }
}
