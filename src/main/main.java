package main;

import config.config;
import java.util.Scanner;

public class main {
    
    public static void view() {
        
        String votersQuery = "SELECT * FROM tbl_users";
        String[] votersHeaders = {"ID", "Contact", "Gender", "Name", "Email", "Type", "Status"};
        String[] votersColumns = {"u_id", "u_contactN", "u_gender", "u_name", "u_email", "u_type", "u_status"};
        
        config db = new config();
        db.viewRecords(votersQuery, votersHeaders, votersColumns);
    }
    
    public static void viewproduct() {
        
        String votersQuery = "SELECT * FROM tbl_items";
        String[] votersHeaders = {"ID", "Product Name", "Product description"};
        String[] votersColumns = {"i_id", "i_name", "i_description"};
        
        config db = new config();
        db.viewRecords(votersQuery, votersHeaders, votersColumns);
    }
    
    public static void first() {
        int choice;
        char cont;
        
        Scanner sc = new Scanner(System.in);
        config db = new config();
        
        do {
            
            System.out.println("===== MAIN MENU =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    
                    System.out.print("Enter email: ");
                    String contacts = sc.next();
                    System.out.print("Enter password: ");
                    String pass = sc.next();
                    
                    while (true) {
                        
                        String qry = "SELECT * FROM tbl_users WHERE u_email = ? AND u_pass = ?";
                       java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, contacts, pass);
                        
                        if (result.isEmpty()) {
                            System.out.println("INVALID CREDENTIALS");
                            break;
                        } else {
                            java.util.Map<String, Object> user = result.get(0);
                                String stat = user.get("u_status").toString();
                                String type = user.get("u_type").toString();
                                if(stat.equals("Pending")){
                                    System.out.println("Account is Pending, Contact the Admin! tel. no. 09750788092");
                                    break;
                                }else{
                                    System.out.println("LOGIN SUCCESS!");
                                    if(type.equals("Admin")){
                                        System.out.println("WELCOME TO ADMIN DASHBOARD");
                                        System.out.println("1. Approve Account!");
                                        int respo = sc.nextInt();
                                        
                                            switch(respo){
                                                case 1:
                                                    view();
                                                    System.out.print("Enter ID to Approve: ");
                                                    int id = sc.nextInt();
                                                    
                                                    String sql = "UPDATE tbl_users SET u_status = ? WHERE u_id = ?";
                                                    db.updateRecord(sql, "Approved", id);
                                                    break;
                                            }
                                    } else if (type.equals("Staff")){
                                        System.out.println("WELCOME TO STAFF DASHBOARD");
                                                log();
                                        
                                    }
                                    
                                    break;
                                }
                            
                        }
                    }
                break;
                
            case 2:
                    System.out.print("Enter Number: ");
                    String num = sc.next();
                    System.out.print("Enter Gender: ");
                    String gen =  sc.next();
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    
                    System.out.print("Enter user email: ");
                    String contact = sc.next();//
                    
                    
                    
                        while (true) {
                            
                            String qry = "SELECT * FROM tbl_users WHERE u_email = ?";
                            java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, contact);

                            if (result.isEmpty()) {
                                break;
                            } else {
                                System.out.print("Email already exists, Enter other Email: ");
                                contact = sc.next();
                            }
                        }
                        
                        
                    System.out.print("Enter user Type (1 - Admin/2 - Staff): ");
                    int role = sc.nextInt();
                        while(role > 2 || role < 1){
                            System.out.print("Invalid, choose between 1 & 2 only: ");
                            role = sc.nextInt();
                        }
                    String tp = "";
                        if(role == 1){
                            tp = "Admin";
                        }else{
                            tp = "Staff";
                        }
                        
                    System.out.print("Enter user password: ");
                    String pas = sc.next();
                    
                    
                    String sql = "INSERT INTO tbl_users(u_contactN, u_gender, u_name, u_email, u_pass, u_type, u_status) VALUES ( ?, ?, ?, ?, ?, ?, ?)";
                    db.addRecord(sql, num, gen, name, contact, pas, tp, "Pending" );
                    break;

                case 3:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
            
            System.out.print("Do you want to continue? (Y/N): ");
            cont = sc.next().charAt(0);
            
        }while (cont == 'Y' || cont == 'y');
        
        System.out.println("Thank you! Program ended.");
            
    }
    
    public static void main(String[] args) {
        
        first(); 
        
    }
    
     public static void log() {
        Scanner sc = new Scanner(System.in);
        config db = new config();

        System.out.println("Welcome to Grocery System!");
        System.out.println("1. Items");
        System.out.println("2. Stocks");
        System.out.println("3. Exit");
        System.out.print("Enter option: ");
        int option = sc.nextInt();
        
        switch(option) {
            case 1:
                config.connectDB();
                System.out.println("1. Add Item");
                System.out.println("2. Update Item");
                System.out.println("3. Delete Item");
                System.out.println("4. View Item");
                System.out.print("Enter action: ");
                int action = sc.nextInt();
                
                switch(option) {
                    case 1:
                        System.out.print("Enter item name: ");
                        String iname = sc.next();
                        System.out.print("Enter description: ");
                        String ides = sc.next();
                        
                        String sqlAdd = "INSERT INTO tbl_items(i_name, i_description) VALUES(?, ?)";
                        db.addRecord(sqlAdd, iname, ides);
                        
                        System.out.print("Press 'y' to continue or 'n' to close: ");
                        String choice = sc.next();
                        
                            while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {

                            System.out.println("Invalid choice! Please press only 'y' or 'n'.");
                            System.out.print("Press 'y' to update another dog or 'n' to return: ");
                            choice = sc.next();

                            }
                            
                            if (choice.equalsIgnoreCase("Y")){
                            log();
     
                            }
                                break;
                    case 2:
                        
                        viewproduct();
                        
                        System.out.print("Enter ID to update: ");
                        int id = sc.nextInt();
                        System.out.print("Enter new item name: ");
                        iname = sc.next();
                        System.out.print("Enter new item description: ");
                        ides = sc.next();
                        
                        String qry = "UPDATE tbl_items SET i_name = ?, i_description = ? WHERE i_id = ?";
                        db.updateRecord(qry, iname, ides, id);
                        
                        System.out.print("Press 'y' to continue or 'n' to close: ");
                         choice = sc.next();
                    
                    while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {
                    
                        System.out.println("Invalid choice! Please press only 'y' or 'n'.");
                        System.out.print("Press 'y' to update another dog or 'n'to return: ");
                        choice = sc.next();
                }
                    
                    if (choice.equalsIgnoreCase("y")) {
                    log();
                    }
                    
                        break;
                        
                    case 3:
                        viewproduct();
                        System.out.print("Enter user ID to delete: ");
                        int idDel = sc.nextInt();
                        String sqlDelete = "DELETE FROM tbl_items WHERE i_id = ?";
                        db.deleteRecord(sqlDelete, idDel);
                        
                        System.out.print("Press 'y' to continue or 'n' to close: ");
                        choice = sc.next();
                        
                    while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {
                    
                    System.out.println("Invalid choice! Please press only 'y' or 'n'.");
                    System.out.print("Press 'y' to update another dog or 'n' to return: ");
                    choice = sc.next();
                    
                    }
                    
                    if (choice.equalsIgnoreCase("y")) {
                    log();
                    }
                    
                        break;
                        
                    case 4:
                        viewproduct();
                        System.out.print("Press 'y' to continue or 'n' to close: ");
                        choice = sc.next();
                        
                    while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {
                        
                        System.out.println("Invalid choice! Please press only 'y' or 'n'.");
                        System.out.print("Prss 'y' to update another dog or 'n' to return: ");
                        choice = sc.next();
                        
                        
                    }
                    
                    if (choice.equalsIgnoreCase("yes")) {
                    log();    
                    }
                    
                        break;
                    default:
                        log();
                }
                break;
                
            case 2:
                break;
                
            case 3:
                System.exit(0);
                break;
                
            default:            
        }
  }
     
}
        
    
        
    
    
        
    
    