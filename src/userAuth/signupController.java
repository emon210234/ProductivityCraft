package userAuth;

import dataAccess.userFile;
import java.io.*;
public class signupController {
    private final userFile fileHandler;
    
    public signupController(){
        this(new userFile());
    }

    // Lets tests pass in a stub so they don't write to users.txt
    public signupController(userFile fileHandler){
        this.fileHandler = fileHandler;
    }
    
    public void saveUserInfo(String userName, String password) {
        fileHandler.saveUserInfo(userName, password);
    }
}
