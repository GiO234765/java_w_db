package user_api;

import java.util.Scanner;

import user_api.Services.UserIDService;
public class checking_string{
    public static void main(String[] args) {
        //Obj
        UserIDService se = new UserIDService();
        checking_string ch = new checking_string();
        Scanner cin = new Scanner(System.in);
        String str = new String("How are you doing?"+"!!");
        //Checking the end of the string
        System.out.println(str.endsWith("!!"));

        //Practice with the condition input username
        String  username;
        while (true){
             System.out.print(" Enter your username[only 5 letter]:");
        username = cin.nextLine();
        if(username.length()>5){
            System.out.print("Username contain only 5 letter of the username");
        }else{
            break;
         }
        }
        int user_id;
       while (true) {
    System.out.print("Enter Your User ID: ");
    user_id = cin.nextInt();
    
    // 2. Change 'ch' to 'userService'
    if (se.IDService(user_id)) {
        break;
    } else {
        System.out.println("User Id can contain only 4 digit number!");
    }
}
       String st = username+" "+user_id;
        System.out.println(st);
    }
}
