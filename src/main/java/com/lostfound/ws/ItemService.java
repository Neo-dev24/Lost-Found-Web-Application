/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lostfound.ws;

import com.lostfound.dao.ItemDAO;
import com.lostfound.model.Item;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author siyan
 */

@WebService(serviceName = "ItemService")
public class ItemService {
    private final ItemDAO dao = new ItemDAO();

    @WebMethod
    public List<Item> viewAllItems() {
        try {
            return dao.getAll();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @WebMethod
    public List<Item> viewUnclaimedItems() {
        try {
            return dao.getUnclaimed();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}