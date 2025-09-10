/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample.controllers;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import sample.dto.I_List;
import sample.dto.KOL;
import sample.dto.Platform;
import sample.utils.Utils;

/**
 *
 * @author ADMIN
 */
public class KOLList extends ArrayList<KOL> implements I_List {

    private ArrayList<Platform> listPlatform = new ArrayList();

    public ArrayList<Platform> getListPlatform() {
        return listPlatform;
    }

    public void setListPlatform(ArrayList<Platform> listPlatform) {
        this.listPlatform = listPlatform;
    }

    @Override
    public boolean loadPlatFormFile(String filePath) {
        boolean check = true;
        File file = new File(filePath);
        if (file.exists()) {
            try {
                FileReader fr = new FileReader(filePath);
                BufferedReader br = new BufferedReader(fr);
                String line = br.readLine();
                while ((line = br.readLine()) != null) {
                    String platformField[] = line.split(",");
                    if (platformField.length == 3) {
                        String id = platformField[0].trim();
                        String name = platformField[1].trim();
                        String description = platformField[2].trim();
                        listPlatform.add(new Platform(id, name, description));
                    }
                }
            } catch (Exception e) {
                check = false;
            }
        }
        return check;
    }

    @Override
    public boolean newRegistration() {
        boolean check = true;
        String id = Utils.regexString("Enter ID(BT,FS,BC,GM,TL and 6 digit): ", "Wrong format.", Utils.ID_FORMAT);
        if (getKOLByID(id) != null) {
            System.out.println("Duplicated KOL ID.");
            check = false;
        }

        String platformCode = Utils.getString("Enter Platform Code: ", "Not blank.Input again!");
        if (getPlatformByCode(platformCode) == null) {
            System.out.println("Not found Platform Code.Input again!");
            check = false;
        }

        if (check) {
            KOL k = new KOL();
            k.setId(id);
            k.setPlatformCode(platformCode);
            k.create();
            this.add(k);
        }
        return check;
    }

    @Override
    public Platform getPlatformByCode(String code) {
        Platform p = null;
        for (Platform platform : listPlatform) {
            if (platform.getCode().equalsIgnoreCase(code)) {
                p = platform;
            }
        }
        return p;
    }

    private KOL getKOLByID(String id) {
        KOL k = null;
        for (KOL kol : this) {
            if (kol.getId().equalsIgnoreCase(id)) {
                k = kol;
            }
        }
        return k;
    }

    @Override
    public boolean updateRegistration() {
        boolean check = false;
        String code = Utils.getString("Enter Code: ", "Not blank!");
        KOL k = getKOLByID(code);
        if (k != null) {

            showInforKOL(k);

            k.update();
            System.out.print("Enter New PlatformCode: ");
            String newPlatform = Utils.sc.nextLine();
            if (!newPlatform.isEmpty()) {
                if (getPlatformByCode(newPlatform) == null) {
                    System.out.println("Not Found Platform Code.");
                } else {
                    k.setPlatformCode(newPlatform);
                }
            }
            check = true;
        }
        return check;
    }

    private void showInforKOL(KOL k) {
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("KOL ID    | Name          | Phone      | Platform | Followers  | Comission");
        System.out.println("--------------------------------------------------------------------------");
        Platform p = getPlatformByCode(k.getPlatformCode());
        System.out.printf("%-10s| %-14s| %-11s| %-9s| %-11d| %-12s\n", k.getId(), k.getName(), k.getPhone(),
                p.getName(), k.getFollower(), k.getCommissionRate() + "%");
        System.out.println("--------------------------------------------------------------------------");
    }

    @Override
    public boolean deleteRegistered() {
        boolean check = false;
        String id = Utils.getString("Nhap ID xoa; ", "sai");
        KOL k = getKOLByID(id);
        if (k != null) {
            showInforKOL(k);
            String confirfm = Utils.regexString("Ban fco muon xoa(y/n0: ", "sai", "^[Y|y|n|N]$");
            if (confirfm.equalsIgnoreCase("Y")) {
                this.remove(k);
                check = true;
            } else {
                System.out.println("ban da huy");
            }
        }
        return check;
        
            
    }

    @Override
    public void displayRegisteredList() {
        if (this.isEmpty()) {
            System.out.println("No KOLs have registered yet.");
        } else {
            showInforListKOL(this);
        }
    }

    @Override
    public void showInforListKOL(ArrayList<KOL> list) {
        if (list.isEmpty()) {
            System.out.println("List empty.");
        } else {
            System.out.println("--------------------------------------------------------------------------");
            System.out.println("KOL ID    | Name          | Phone      | Platform | Followers  | Comission");
            System.out.println("--------------------------------------------------------------------------");
            for (KOL k : list) {
                Platform p = getPlatformByCode(k.getPlatformCode());
                System.out.printf("%-10s| %-14s| %-11s| %-9s| %-11d| %-12s\n", k.getId(), k.getName(), k.getPhone(),
                        p.getName(), k.getFollower(), k.getCommissionRate() + "%");
            }
            System.out.println("--------------------------------------------------------------------------");
        }
    }

    @Override
    public ArrayList<KOL> searchKOLByName(String name) {
        ArrayList<KOL> listResult = new ArrayList();
        for (KOL k : this) {
            if (k.getName().toLowerCase().contains(name.toLowerCase())) {
                listResult.add(k);
            }
        }
        return listResult;
    }

    @Override
    public ArrayList<KOL> filterByCategory(String category) {
        ArrayList<KOL> listResult = new ArrayList();
        for (KOL k : this) {
            if (k.getId().toLowerCase().contains(category.toLowerCase())) {
                listResult.add(k);
            }
        }
        return listResult;
    }

    @Override
    public boolean statisticsRegistration() {
        boolean check = false;
        if (!this.isEmpty()) {
            System.out.println("Statistics of Registration by Platform: ");
            System.out.println("|Platform            | Number Of KOLs     | Avg. Comission Rate");
            for (Platform p : listPlatform) {
                int count = 0;
                for (KOL k : this) {
                    if (p.getCode().equalsIgnoreCase(k.getPlatformCode())) {
                        count++;
                    }
                }
                double avg = ((count * 100) / this.size());
                System.out.printf("|%-20s| %-19d| %-20.1f|\n", p.getName(), count, avg);
            }
            check = true;
        }
        return check;
    }

    @Override
    public boolean loadData(String filePath) {
        boolean check = true;
        File file = new File(filePath);
        if (file.exists()) {
            ArrayList<KOL> listFile = new ArrayList();
            try {
                FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis);
                listFile = (ArrayList<KOL>) ois.readObject();
                ois.close();
                fis.close();
            } catch (Exception e) {
                check = false;
            }
            if (!listFile.isEmpty()) {
                for (KOL k : listFile) {
                    this.add(k);
                }
            }
        }
        return check;
    }

    @Override
    public boolean saveData(String filePath) {
        boolean check = true;
        try {
            FileOutputStream fos = new FileOutputStream(filePath);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(this);
            oos.close();
            fos.close();
        } catch (Exception e) {
            check = false;
        }
        return check;
    }
}
