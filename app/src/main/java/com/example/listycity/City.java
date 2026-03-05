package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable {

    /** The name of the city */
    private String city;

    /** The name of the province */
    private String province;

    /**
     * Constructor for City
     * @param city The name of the city
     * @param province The name of the province
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city
     * @return The city name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Returns the name of the province
     * @return The province name
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city alphabetically by name
     * @param o The object to compare to
     * @return negative, zero, or positive integer
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }

    /**
     * Checks if two city objects are equal based on city name and province
     * @param o The object to compare to
     * @return true if the cities are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City other = (City) o;
        return this.city.equals(other.city) && this.province.equals(other.province);
    }

    /**
     * Returns a hash code for this city
     * @return The hash code
     */
    @Override
    public int hashCode() {
        return city.hashCode() * 31 + province.hashCode();
    }
}