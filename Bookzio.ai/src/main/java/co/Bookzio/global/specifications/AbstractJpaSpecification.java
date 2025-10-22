package co.Bookzio.global.specifications;

import co.Bookzio.global.entity.AbstractTransactionalEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


public abstract class AbstractJpaSpecification<T extends AbstractTransactionalEntity> {

    /**
     * Generic "like" specification for any field
     *
     * @param fieldName  the entity field name
     * @param value      the value to search
     * @param ignoreCase whether to ignore case (for Strings)
     * @return Specification<T>
     */
    protected Specification<T> like(String fieldName, String value, boolean ignoreCase) {
        return (root, query, cb) -> {
            if (value == null || value.isEmpty()) return null;

            if (ignoreCase) {
                return cb.like(cb.lower(root.get(fieldName)), "%" + value.toLowerCase() + "%");
            } else {
                return cb.like(root.get(fieldName), "%" + value + "%");
            }
        };
    }

    /**
     * Generic "equal" specification for any field
     *
     * @param fieldName  the entity field name
     * @param value      value to match
     * @param ignoreCase whether to ignore case for Strings
     * @return Specification<T>
     */
    protected Specification<T> equal(String fieldName, Object value, boolean ignoreCase) {
        return (root, query, cb) -> {
            if (value == null) return null;

            if (ignoreCase && value instanceof String) {
                return cb.equal(cb.lower(root.get(fieldName)), ((String) value).toLowerCase());
            } else {
                return cb.equal(root.get(fieldName), value);
            }
        };
    }


    /**
     * Greater Than or Equal To (GTE)
     */
    protected <Y extends Comparable<? super Y>> Specification<T> gte(String fieldName, Y value) {
        return (root, query, cb) -> {
            if (value == null) return null;
            return cb.greaterThanOrEqualTo(root.get(fieldName), value);
        };
    }

    /**
     * Less Than or Equal To (LTE)
     */
    protected <Y extends Comparable<? super Y>> Specification<T> lte(String fieldName, Y value) {
        return (root, query, cb) -> {
            if (value == null) return null;
            return cb.lessThanOrEqualTo(root.get(fieldName), value);
        };
    }

    /**
     * Between (inclusive)
     */
    protected <Y extends Comparable<? super Y>> Specification<T> between(String fieldName, Y start, Y end) {
        return (root, query, cb) -> {
            if (start == null && end == null) return null;
            if (start != null && end != null) return cb.between(root.get(fieldName), start, end);
            if (start != null) return cb.greaterThanOrEqualTo(root.get(fieldName), start);
            return cb.lessThanOrEqualTo(root.get(fieldName), end);
        };
    }

    /**
     * In collection
     */
    protected <Y> Specification<T> in(String fieldName, Collection<Y> values) {
        return (root, query, cb) -> {
            if (values == null || values.isEmpty()) return null;
            return root.get(fieldName).in(values);
        };
    }

    /**
     * Generic "like" specification for multiple fields.
     * Matches the given value against any of the provided fields (OR condition).
     *
     * @param value      the value to search
     * @param ignoreCase whether to ignore case (for Strings)
     * @param fieldNames one or more entity field names
     * @return Specification<T>
     */
    protected Specification<T> likeMultiple(String value, boolean ignoreCase, String... fieldNames) {
        return (root, query, cb) -> {
            if (value == null || value.isEmpty() || fieldNames == null || fieldNames.length == 0)
                return null;

            // Build predicates for all fields
            List<Predicate> predicates = new ArrayList<>();
            for (String field : fieldNames) {
                if (ignoreCase) {
                    predicates.add(cb.like(cb.lower(root.get(field)), "%" + value.toLowerCase() + "%"));
                } else {
                    predicates.add(cb.like(root.get(field), "%" + value + "%"));
                }
            }

            // Combine predicates using OR (any field match)
            return cb.or(predicates.toArray(Predicate[]::new));
        };
    }

}
