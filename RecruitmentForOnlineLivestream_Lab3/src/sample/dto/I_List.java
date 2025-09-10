/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample.dto;

import java.util.ArrayList;

/**
 *
 * @author ADMIN
 */
public interface I_List {
    boolean loadPlatFormFile(String filePath);
    boolean newRegistration();
    Platform getPlatformByCode(String code);
    boolean updateRegistration();
    void displayRegisteredList();
    void showInforListKOL(ArrayList<KOL> list);
    boolean deleteRegistered();
    ArrayList<KOL> searchKOLByName(String name);
    ArrayList<KOL> filterByCategory(String category);
    boolean statisticsRegistration();
    boolean loadData(String filePath);
    boolean saveData(String filePath);
}
