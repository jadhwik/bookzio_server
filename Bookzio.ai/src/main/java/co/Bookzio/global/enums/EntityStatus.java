package co.Bookzio.global.enums;

import lombok.Getter;

@Getter
public enum EntityStatus {

    ACTIVE(0, "Active"),
    INACTIVE(1, "Inactive"),
    DELETED(2, "Deleted");

    private final Integer order;
    private final String displayName;

    EntityStatus(Integer order, String displayName) {
        this.order = order;
        this.displayName = displayName;
    }


}
