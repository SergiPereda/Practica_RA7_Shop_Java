/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import main.Payable;

/**
 *
 * @author Sergi
 */
public class Client extends Person implements Payable {
    
    private int member_id;   
    private Amount balance;    
    
    final static int MEMBER_ID = 456;
    final static Amount BALANCE = new Amount(50);

    public Client(String name) {
        super(name);
        this.member_id = 456;
        this.balance = BALANCE;
    }
    
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    

    public int getMember_id() {
        return member_id;
    }

    public void setMember_id(int member_id) {
        this.member_id = member_id;
    }
    
    public Amount getBalance() {
        return balance;
    }

    public void setBalance(Amount balance) {
        this.balance = balance;
    }

//    @Override
//    public boolean pay(Amount amount) {
//        if (totalAmount > 0) {
//            return true;
//        } else {
//            return false;
//        }
//    }
//    
    
    
    
}
