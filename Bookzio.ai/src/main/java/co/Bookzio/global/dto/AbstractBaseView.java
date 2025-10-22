package co.Bookzio.global.dto;

import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public class AbstractBaseView {

    private Long id;
    private Long version;
}
