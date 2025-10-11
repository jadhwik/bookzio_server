package co.Bookzio.ai.global.dto;

import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public class AbstractBaseView {

    private Long id;
    private Long version;
}
