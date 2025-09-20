/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.newssl.FunctionsSystem;

/**
 *
 * @author user
 */
public class SpecsData implements java.io.Serializable{
    private String Model;
    private String Type;
    private Double Price;

    /**
     * @return the model
     */
    public String getModel() {
        return Model;
    }

    /**
     * @param Model the model to set
     */
    public void setModel(String Model) {
        this.Model = Model;
    }

    /**
     * @return the type
     */
    public String getType() {
        return Type;
    }

    /**
     * @param type the type to set
     */
    public void setType(String type) {
        this.Type = type;
    }

    /**
     * @return the price
     */
    public Double getPrice() {
        return Price;
    }

    /**
     * @param Price the price to set
     */
    public void setPrice(Double Price) {
        this.Price = Price;
    }
}
