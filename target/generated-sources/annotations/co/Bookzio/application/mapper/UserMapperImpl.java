package co.Bookzio.application.mapper;

import co.Bookzio.application.dtos.users.UserRequests;
import co.Bookzio.application.dtos.users.UsersView;
import co.Bookzio.application.entity.User;
import co.Bookzio.global.enums.EntityStatus;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-22T08:17:01+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.11 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User map(UserRequests.UserCreateDto userCreateDto) {
        if ( userCreateDto == null ) {
            return null;
        }

        User user = new User();

        user.setName( userCreateDto.name() );
        user.setEmail( userCreateDto.email() );
        user.setPhoneNumber( userCreateDto.phoneNumber() );
        user.setAddress( userCreateDto.address() );
        user.setCity( userCreateDto.city() );
        user.setState( userCreateDto.state() );
        user.setPincode( userCreateDto.pincode() );
        user.setInitiatedById( userCreateDto.initiatedById() );

        user.setStatus( EntityStatus.ACTIVE );

        return user;
    }

    @Override
    public UsersView getView(User user) {
        if ( user == null ) {
            return null;
        }

        UsersView usersView = new UsersView();

        usersView.setName( user.getName() );
        usersView.setEmail( user.getEmail() );
        usersView.setPhoneNumber( user.getPhoneNumber() );
        usersView.setAddress( user.getAddress() );
        usersView.setCity( user.getCity() );
        usersView.setState( user.getState() );
        usersView.setPincode( user.getPincode() );
        usersView.setInitiatedById( user.getInitiatedById() );

        return usersView;
    }
}
