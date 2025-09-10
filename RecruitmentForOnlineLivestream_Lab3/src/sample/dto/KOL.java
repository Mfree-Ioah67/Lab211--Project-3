/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample.dto;

import java.io.Serializable;
import sample.utils.Utils;

/**
 *
 * @author ADMIN
 */
public class KOL implements Workable,Serializable{
    private String id;
    private String name;
    private String phone;
    private String email;
    private String platformCode;
    private int follower;
    private int commissionRate;

    public KOL() {
    }

    public KOL(String id, String name, String phone, String email, String platformCode, int follower, int commissionRate) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.platformCode = platformCode;
        this.follower = follower;
        this.commissionRate = commissionRate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPlatformCode() {
        return platformCode;
    }

    public void setPlatformCode(String platformCode) {
        this.platformCode = platformCode;
    }

    public int getFollower() {
        return follower;
    }

    public void setFollower(int follower) {
        this.follower = follower;
    }

    public int getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(int commissionRate) {
        this.commissionRate = commissionRate;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + phone + "," + email + "," + platformCode + "," + follower + "," + commissionRate;
    }

    @Override
    public void display() {
        System.out.println(toString());
    }

    @Override
    public boolean create() {
        boolean check = false;
        try {
            name = Utils.regexString("Enter Name: ", "5 to 30 characters", Utils.NAME_FORMAT);
            phone = Utils.regexString("Enter Phone: ", "Wrong format phone.", Utils.PHONE_FORMAT);
            email = Utils.regexString("Enter Email: ", "Wrong format email.", Utils.EMAIL_FORMAT);
            follower = Utils.getAnInteger("Enter Number Of Follower: ", "More than 0", 0);
            if(follower > 1000000){
                commissionRate  = 25;
            }else{
                commissionRate = 20;
            }
            check = true;
        } catch (Exception e) {
        }
        return check;
    }

    @Override
    public boolean update() {
        boolean check = false;
        try {
            name = Utils.updateRegexString("Enter Name: ", name, Utils.NAME_FORMAT);
            phone = Utils.updateRegexString("Enter Phone: ", phone, Utils.PHONE_FORMAT);
            email = Utils.updateRegexString("Enter Email: ", email, Utils.EMAIL_FORMAT);
            follower = Utils.updateAnInteger("Enter Number Of Follower: ", follower, 0);
            if(follower > 1000000){
                commissionRate  = 25;
            }else{
                commissionRate = 20;
            }
            check = true;
        } catch (Exception e) {
        }
        return check;
    }
    
    
}
