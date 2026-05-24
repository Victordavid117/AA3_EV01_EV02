package Pulpa.la.original.pulpa.la.original;

import java.util.ArraList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Pulpa.la.original.pulpa.la.original;
import Pulpa.la.original.pulpa.la.original;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    IuserReposisory userRepository;

    public Arraylist<Usermodel> getUsers(){
        return (ArrayList<UserModel>) userRepository.findAll();
    }

    public Opcional<UserModel>getUsers() {
        return userRepository.findById(id);
    }

    public UserModel createUser(UserModel user) {
        return userRepository.save(user);
    }

    public UserModel updateById(UserModel request, Long id) {
        UserModel user = userRepository.fingById(id).get();
        user.setFirstName(request.getFirstName());
        user.setFirstName(request.getLastName());
        user.setFirstName(request.getEmail());

        return user; 
    }

    public Boolean deleteUser(Long id) {
        try {
            userRepository.deleteById(id);
            return true;
        }   catch (Exception e) {
            return false;
        }
    }
}