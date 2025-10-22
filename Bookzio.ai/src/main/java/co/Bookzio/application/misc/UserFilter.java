package co.Bookzio.application.misc;


import co.Bookzio.global.misc.BaseFilter;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserFilter extends BaseFilter {
    private String name;
    private String email;
    private String phoneNumber;
    private String address;
    private String city;
    private String state;
    private String pincode;
    private String initiatedById;

}
