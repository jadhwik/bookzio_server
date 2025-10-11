package co.Bookzio.ai.global.dto;

import co.Bookzio.ai.global.enums.EntityStatus;
import jakarta.persistence.MappedSuperclass;

import java.time.LocalDateTime;

@MappedSuperclass
public class AbstractDetailedView extends AbstractBaseView{
    private LocalDateTime createOn;
    private LocalDateTime updatedOn;
    private EntityStatus status;
}
