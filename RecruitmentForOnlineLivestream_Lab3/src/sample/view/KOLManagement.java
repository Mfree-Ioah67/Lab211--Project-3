/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample.view;

import java.util.ArrayList;
import sample.controllers.KOLList;
import sample.controllers.Menu;
import sample.dto.I_List;
import sample.dto.KOL;
import sample.utils.Utils;

/**
 *
 * @author ADMIN
 */
public class KOLManagement {

    public static void main(String[] args) {
        Menu menu = new Menu("KOL Recruitment for Online Livestream Sales Campaign.");
        menu.addMenu("1. New Registration.");
        menu.addMenu("2. Update Registration Information.");
        menu.addMenu("3. Display Registration List");
        menu.addMenu("4. Delete Registration Information.");
        menu.addMenu("5. Search KOLs by Name.");
        menu.addMenu("6. Filter Date by Category.");
        menu.addMenu("7. Statics of Registration Numbers by Platform.");
        menu.addMenu("8. Save Data to File.");
        menu.addMenu("9. Exit the Program.");

        String filePathPlatform = "src/data/KOLList.csv";
        String filePathKol = "kol_registraions.dat";

        I_List kList = new KOLList();
        kList.loadPlatFormFile(filePathPlatform);
        kList.loadData(filePathKol);

        int choice;
        do {
            menu.printMenu();
            choice = menu.getChoice();
            switch (choice) {
                case 1:
                    if (kList.newRegistration()) {
                        System.out.println("Registration successfull.");
                    } else {
                        System.out.println("Registration fail.");
                    }
                    break;
                case 2:
                    if (kList.updateRegistration()) {
                        System.out.println("Update successfull.");
                    } else {
                        System.out.println("Update fail.");
                    }
                    break;
                case 3:
                    kList.displayRegisteredList();
                    break;
                case 4:
                    if (kList.deleteRegistered()) {
                        System.out.println("Delete successfull.");
                    } else {
                        System.out.println("Delete fail.");
                    }
                    break;
                case 5:
                    String name = Utils.getString("Enter Name: ", "Not blank!");
                    ArrayList<KOL> list = kList.searchKOLByName(name);
                    kList.showInforListKOL(list);
                    break;
                case 6:
                    System.out.println("BT: Beauty | FS: Fashion | BC: Broadcasting | GM: Gaming | TL: Travel");
                    String category = Utils.getString("Enter Category: ", "Not blank.");
                    ArrayList<KOL> listCategory = kList.filterByCategory(category);
                    kList.showInforListKOL(listCategory);
                    break;
                case 7:
                    if (!kList.statisticsRegistration()) {
                        System.out.println("List empty.Not statistics registration");
                    }
                    break;
                case 8:
                    if (kList.saveData(filePathKol)) {
                        System.out.println("Save file successful.");
                    } else {
                        System.out.println("Save file fail.");
                    }
                    break;
                case 9:
                    System.out.println("Exist!");
                    break;
            }
        } while (choice != 9);
    }
}
