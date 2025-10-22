package co.Bookzio.application.service.impl;

import co.Bookzio.application.dao.UserDao;
import co.Bookzio.application.dtos.users.UserRequests;
import co.Bookzio.application.dtos.users.UsersView;
import co.Bookzio.application.entity.User;
import co.Bookzio.application.mapper.UserMapper;
import co.Bookzio.application.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserDao userDao;
    private final UserMapper userMapper;

    @Override
    public UsersView create(UserRequests.UserCreateDto userCreateDto) {
        User user = userMapper.map(userCreateDto);
        userDao.save(user);
        return userMapper.getView(user);
    }

}
