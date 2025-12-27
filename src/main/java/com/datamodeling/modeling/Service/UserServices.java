package com.datamodeling.modeling.Service;

import com.datamodeling.modeling.Model.User;
import java.util.List;

public interface UserServices {
    User create(User user);
    User getById(long id);
    List<User> getAll();
    User update(long id,User user);
    boolean delete(long id);
}
