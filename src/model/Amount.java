/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Sergi
 */
public class Amount {
    
    private double value;    
    private String currency = "euro";

    public Amount(double value) {
        this.value = value;
    }

    /**
     * Get the value of value
     *
     * @return the value of value
     */
    public double getValue() {
        return value;
    }

    /**
     * Set the value of value
     *
     * @param value new value of value
     */
    public void setValue(double value) {
        this.value = value;
    }
    
    /**
     * Get the value of currency
     *
     * @return the value of currency
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * Set the value of currency
     *
     * @param currency new value of currency
     */
    public void setCurrency(String currency) {
        this.currency = currency;
    }

    


    
}
