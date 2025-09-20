/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.newssl.FunctionsSystem;

/**
 *
 * @author user
 */
public class Stock implements java.io.Serializable{
    private String product_id;
    private String product_name;
    private Double product_price;
    private Double product_amount;
    private String product_detail;

    /**
     * @return the product_id
     */
    public String getProduct_id() {
        return product_id;
    }

    /**
     * @param product_id the product_id to set
     */
    public void setProduct_id(String product_id) {
        this.product_id = product_id;
    }

    /**
     * @return the product_name
     */
    public String getProduct_name() {
        return product_name;
    }

    /**
     * @param product_name the product_name to set
     */
    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    /**
     * @return the product_price
     */
    public Double getProduct_price() {
        return product_price;
    }

    /**
     * @param product_price the product_price to set
     */
    public void setProduct_price(Double product_price) {
        this.product_price = product_price;
    }

    /**
     * @return the product_amount
     */
    public Double getProduct_amount() {
        return product_amount;
    }

    /**
     * @param product_amount the product_amount to set
     */
    public void setProduct_amount(Double product_amount) {
        this.product_amount = product_amount;
    }

    /**
     * @return the product_detail
     */
    public String getProduct_detail() {
        return product_detail;
    }

    /**
     * @param product_detail the product_detail to set
     */
    public void setProduct_detail(String product_detail) {
        this.product_detail = product_detail;
    }
    
}
