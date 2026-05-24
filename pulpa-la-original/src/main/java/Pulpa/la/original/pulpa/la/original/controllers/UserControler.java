package Pulpa.la.original.pulpa.la.original;

import java.util.ArrayList;
import java util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ResquestMapping;
import org.springframework.web.bind.annotation.RestController;

import Pulpa.la.original.pulpa.la.original.UserModel;
import Pulpa.la.original.pulpa.la.original.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.resquestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PatchVariable;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@ResquestMapping("/user")
public class UserControler {
    @Autowired
    Private UserService userService;

    @GetMapping
    public ArrayList<UserModel> getAllUsers(){
        return userService.getUsers();
    }

    @GetMapping("/{id}")
    public Optional<UserModel> getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }

    @postMapping
    public UserModel createUser(@RequestBody String entity) {
        return userService.createUser(user);
        
    }

    @PutMapping(path = "/{id}")
    public UserModel updateUserById(@RequestBody UserModel request, @PatchVariable Long id) {
        return userService.updateUserById(request, id);
    } 
    
    @DeleteMapping(path = "/{id}")
    public Sring deleteUserById(@PathVariable Long id) {
        if(userService.deleterUser(id))
            return"User deleted successfully";
        else
            return "User not found";
    }
}