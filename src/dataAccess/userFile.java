/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dataAccess;

import javax.swing.JOptionPane;
import java.io.*;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

// Each line of users.txt is user:salt:hash (salted PBKDF2, Base64), never the plain password
public class userFile {
    private static final int ITERATIONS = 120000;
    private static final int KEY_BITS = 256;
    public boolean isLoginSuccessful(String enteredUsername, String enteredPassword) {
        try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            boolean userFound = false;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 3) {
                    String usernameFromFile = parts[0];
                    if (usernameFromFile.equals(enteredUsername) && checkPassword(enteredPassword, parts[1], parts[2])) {
                        userFound = true;
                        break;
                    }
                }
            }
            return userFound;
        } catch (FileNotFoundException e) {
            return false; // no users.txt yet means nobody has signed up
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error occurred while reading user information.");
            return false;
        }
    }
    
    public void saveUserInfo(String userName, String password) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("users.txt", true))) {
            // Write username, salt and password hash to file
            byte[] salt = new byte[16];
            new SecureRandom().nextBytes(salt);
            String saltText = Base64.getEncoder().encodeToString(salt);
            writer.write(userName + ":" + saltText + ":" + hashPassword(password, saltText));
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
            // Handle exception
        }
    }

    static String hashPassword(String password, String saltText) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), Base64.getDecoder().decode(saltText), ITERATIONS, KEY_BITS);
            byte[] hash = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(hash);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("PBKDF2 is not available", e);
        }
    }

    static boolean checkPassword(String password, String saltText, String storedHash) {
        // Constant-time compare so the check does not leak how much of the hash matched
        return MessageDigest.isEqual(hashPassword(password, saltText).getBytes(), storedHash.getBytes());
    }
}
