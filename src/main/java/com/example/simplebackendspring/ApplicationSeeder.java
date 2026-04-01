package com.example.simplebackendspring;

import java.util.ArrayList;
import java.util.List;

public class ApplicationSeeder {
    public List<User> getUsers(){
        User user1 = new User(1, "Ivan", "S00273436@atu.ie");
        User user2 = new User(2, "Keshel", "S00273436@atu.ie");
        User user3 = new User(3, "Rayan", "S00273436@atu.ie");
        User user4 = new User(4, "Hui", "S00273436@atu.ie");

        List<User> temp = new ArrayList<User>();
        temp.add(user1);
        temp.add(user2);
        temp.add(user3);
        temp.add(user4);

        return temp;
    }
    // new content
}
