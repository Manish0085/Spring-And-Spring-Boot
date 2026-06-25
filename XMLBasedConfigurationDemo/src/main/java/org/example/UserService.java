package org.example;

import java.util.List;
import java.util.Map;

public class UserService {

//    private String username;
//    public UserService(String username) {
//        this.username = username;
//        System.out.println("User is Created");
//    }


//    private List<String> usernames;
//    public UserService(List<String> usernames) {
//        this.usernames = usernames;
//        System.out.println("Users are Created");
//    }

//    private Map<Integer, String> users;
//    public UserService(Map<Integer, String> users) {
//        this.users = users;
//        System.out.println("Users are Created");
//    }

//    public Map<Integer, String> getUsers() {
//        return users;
//    }

    public UserService() {
        System.out.println("User Constructor created");
    }

    public void init() {
        System.out.println("Post Method called after constructor call");
    }

    public void destroy() {
        System.out.println("Destroy Method called before termination");
    }
}
