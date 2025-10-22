package co.Bookzio.application.dtos.users;

import co.Bookzio.global.dto.AbstractDetailedView;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class UsersView extends AbstractDetailedView {
    private String name;
    private String email;
    private String phoneNumber;
    private String address;
    private String city;
    private String state;
    private String pincode;
    private String initiatedById;
}
