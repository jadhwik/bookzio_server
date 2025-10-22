package co.Bookzio.application.service;

import co.Bookzio.application.dtos.users.UserRequests;
import co.Bookzio.application.dtos.users.UsersView;

public interface UserService {
    UsersView create(UserRequests.UserCreateDto userCreateDto);
}
