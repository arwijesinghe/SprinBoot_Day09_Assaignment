package com.datamodeling.modeling.Service;

import com.datamodeling.modeling.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class UserServicesImpl implements UserServices{

    private final List<User> users = new ArrayList<>();
    private long idCounter = 1;

    @Override
    public User create(User user) {
        user.setId(idCounter++);
        users.add(user);
        return user;
    }

    @Override
    public List<User> getAll() {
        return users;
    }

    @Override
    public User getById(long id) {
        return users.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public User update(long id, User user) {
        for (User u : users) {
            if (u.getId() == id) {
                u.setFirstname(user.getFirstname());
                u.setLastname(user.getLastname());
                u.setEmail(user.getEmail());
                u.setPhoneNo(user.getPhoneNo());
                u.setDob(user.getDob());
                return u;
            }
        }
        return null;
    }

    @Override
    public boolean delete(long id) {
        return users.removeIf(u -> u.getId() == id);
    }
}
