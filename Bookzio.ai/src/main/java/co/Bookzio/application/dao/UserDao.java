package co.Bookzio.application.dao;

import co.Bookzio.application.entity.User;

public interface UserDao {
    void save(User user);

    User get(Long id);
}
