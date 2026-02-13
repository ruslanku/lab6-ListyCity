package com.example.listycity;

import androidx.annotation.Nullable;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City>{
    private String city;
    private String province;

    /**
     * Constructs a new city with the specified city name and province name.
     * @param city city
     * @param province province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     * @return city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Returns the name of the province.
     * @return province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Overrides the generic compareTo() method to a method that compares cities by name.
     * @param o city to compare to
     * @return a negative integer if this city's name comes before parameter city name,
     * zero if the names are equal, or a positive integer if it comes after
     */
    @Override
    public int compareTo(City o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }

    /**
     * Overrides the generic equals() method; checks and compares both city name and province
     * @param obj   the reference object with which to compare.
     * @return true only if both city names and provinces are the same, and false otherwise
     */
    @Override
    public boolean equals(@Nullable Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        City city = (City) obj;
        return Objects.equals(this.getCityName(), city.getCityName()) && Objects.equals(this.getProvinceName(), city.getProvinceName());
    }

    /**
     * Overrides the generic hashCode() method to a method with reference to both city name and
     * province (not used in this lab exercise, but is just a good practice to override both
     * equals() and hashCode() at the same time to use in hash-based collections later).
     * @return hashcode of the city
     */
    @Override
    public int hashCode() {
        return Objects.hash(getCityName(), getProvinceName());
    }
}
