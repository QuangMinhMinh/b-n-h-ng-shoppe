/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

/**
 *
 * @author Nguyen Le Quang Minh
 */


import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.HttpSession;

public class SessionManager {

    private static Map<String, HttpSession> users = new HashMap<>();

    public static boolean isLogged(String username) {
        return users.containsKey(username);
    }

    public static void addUser(String username, HttpSession session) {
        users.put(username, session);
    }

    public static void removeUser(String username) {
        users.remove(username);
    }
}
