package co.Bookzio.application.mapper;

import co.Bookzio.annotations.IgnoreBaseAudit;
import co.Bookzio.application.dtos.users.UserRequests;
import co.Bookzio.application.dtos.users.UsersView;
import co.Bookzio.application.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @IgnoreBaseAudit
    @Mapping(target = "status", constant = "ACTIVE")
    User map(UserRequests.UserCreateDto userCreateDto);

    UsersView getView(User user);
}
