/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.newssl.FunctionsSystem;

/**
 *
 * @author user
 */
public class Dealer implements java.io.Serializable {
    private String deal_id;
    private String deal_name;
    private String deal_phonenum;
    private String deal_address;

    /**
     * @return the deal_id
     */
    public String getDeal_id() {
        return deal_id;
    }

    /**
     * @param deal_id the deal_id to set
     */
    public void setDeal_id(String deal_id) {
        this.deal_id = deal_id;
    }

    /**
     * @return the deal_name
     */
    public String getDeal_name() {
        return deal_name;
    }

    /**
     * @param deal_name the deal_name to set
     */
    public void setDeal_name(String deal_name) {
        this.deal_name = deal_name;
    }

    /**
     * @return the deal_phonenum
     */
    public String getDeal_phonenum() {
        return deal_phonenum;
    }

    /**
     * @param deal_phonenum the deal_phonenum to set
     */
    public void setDeal_phonenum(String deal_phonenum) {
        this.deal_phonenum = deal_phonenum;
    }

    /**
     * @return the deal_address
     */
    public String getDeal_address() {
        return deal_address;
    }

    /**
     * @param deal_address the deal_address to set
     */
    public void setDeal_address(String deal_address) {
        this.deal_address = deal_address;
    }
}
