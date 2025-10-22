package co.Bookzio.global.misc;

import co.Bookzio.global.enums.EntityStatus;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.io.Serializable;
import java.time.ZoneId;

@Getter
@Setter
@MappedSuperclass
public class BaseFilter {
    private EntityStatus[] status;

    private DateFilter date;

    @PositiveOrZero
    private int page = 0;

    @Min(1)
    @Max(1000)
    private int rows = 15;

    private String query;

    private String sortBy;

    private Sort.Direction sortIn = Sort.Direction.DESC;
    private String timezone;

    public void setQ(final String q) {
        this.query = q;
    }

    public EntityStatus[] getStatus() {
        return status == null || status.length == 0 ? new EntityStatus[]{EntityStatus.ACTIVE} : status;
    }

    public Sort sort() {
        return Sort.by(new Sort.Order(sortIn, StringUtils.defaultIfBlank(sortBy, "createdOn")));
    }

    public PageRequest filterPageable() {
        return PageRequest.of(getPage(), getRows(), sort());
    }

    public void validate() {
        if (timezone == null) timezone = ZoneId.systemDefault().getId();
    }


    @Getter
    @Setter
    public static class DateFilter implements Serializable {
        private String field;

        private Long from;

        private Long to;

        public DateFilter() {
        }

        public DateFilter(String field, Long from, Long to) {
            this.field = field;
            this.from = from;
            this.to = to;
        }

        public DateFilter(Long from, Long to) {
            this.from = from;
            this.to = to;
        }
    }


}
