/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.newssl.FunctionsSystem;

/**
 *
 * @author user
 */
public class Customer implements java.io.Serializable{
    private String cus_id;
    private String cus_name;
    private String cus_phonenum;
    private String cus_address;

    /**
     * @return the cus_id
     */
    public String getCus_id() {
        return cus_id;
    }

    /**
     * @param cus_id the cus_id to set
     */
    public void setCus_id(String cus_id) {
        this.cus_id = cus_id;
    }

    /**
     * @return the cus_name
     */
    public String getCus_name() {
        return cus_name;
    }

    /**
     * @param cus_name the cus_name to set
     */
    public void setCus_name(String cus_name) {
        this.cus_name = cus_name;
    }

    /**
     * @return the cus_phonenum
     */
    public String getCus_phonenum() {
        return cus_phonenum;
    }

    /**
     * @param cus_phonenum the cus_phonenum to set
     */
    public void setCus_phonenum(String cus_phonenum) {
        this.cus_phonenum = cus_phonenum;
    }

    /**
     * @return the cus_address
     */
    public String getCus_address() {
        return cus_address;
    }

    /**
     * @param cus_address the cus_address to set
     */
    public void setCus_address(String cus_address) {
        this.cus_address = cus_address;
    }
}
