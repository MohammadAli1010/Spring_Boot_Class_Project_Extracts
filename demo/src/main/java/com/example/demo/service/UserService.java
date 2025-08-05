package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

//    @Autowired
//    private UserRepository userRepository;

    //or

    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getOneUser(Long Id) {
        return userRepository.findById(Id);
    }

    public void saveAUser(User user) {
        userRepository.save(user);
    }

    public Boolean updateUser(Long id, User updatedUser) {
        Optional<User> existinguser = getOneUser(id);
        if (existinguser!=null)
        {
            existinguser.get().setFname(updatedUser.getFname());
            existinguser.get().setLname(updatedUser.getLname());
            existinguser.get().setEmail(updatedUser.getEmail());
            existinguser.get().setPhone(updatedUser.getPhone());
            existinguser.get().setPhone(updatedUser.getPhone());
                if(existinguser.get().getAddress()!=null){
                    existinguser.get().getAddress().setCity(updatedUser.getAddress().getCity());
                    existinguser.get().getAddress().setState(updatedUser.getAddress().getState());
                    existinguser.get().getAddress().setCountry(updatedUser.getAddress().getCountry());
                    existinguser.get().getAddress().setZipCode(updatedUser.getAddress().getZipCode());
                    existinguser.get().getAddress().setStreet(updatedUser.getAddress().getStreet());
                }
                userRepository.save(existinguser.get());
            return true;

        }
        return false;
    }

    public Boolean deleteAUser(Long Id) {
        Optional<User> existinguser = getOneUser(Id);
        if (existinguser!=null)
        {
            userRepository.delete(existinguser.get());
            return true;
        }
        return false;
    }


}
