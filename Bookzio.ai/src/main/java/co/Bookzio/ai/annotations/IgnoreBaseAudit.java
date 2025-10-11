package co.Bookzio.ai.annotations;

import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD,ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Mappings({
        @Mapping(target ="id",ignore = true ),
        @Mapping(target ="version",ignore = true ),
        @Mapping(target ="createOn",ignore = true ),
        @Mapping(target ="updatedOn",ignore = true )
})
public @interface IgnoreBaseAudit {


}
