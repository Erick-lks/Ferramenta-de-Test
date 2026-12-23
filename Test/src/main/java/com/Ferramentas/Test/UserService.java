package com.Ferramentas.Test;


import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    List<User> users = new ArrayList<>();

    public List<User> create(User user){

        if(users.contains(user)){
            throw  new RuntimeException("Usuario ja Criado");
        }
        users.add(user);
        return users;

    }



}
