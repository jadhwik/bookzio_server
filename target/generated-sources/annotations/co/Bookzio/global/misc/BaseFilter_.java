package co.Bookzio.global.misc;

import co.Bookzio.global.enums.EntityStatus;
import co.Bookzio.global.misc.BaseFilter.DateFilter;
import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.MappedSuperclassType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import org.springframework.data.domain.Sort.Direction;

@StaticMetamodel(BaseFilter.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class BaseFilter_ {

	public static final String DATE = "date";
	public static final String TIMEZONE = "timezone";
	public static final String QUERY = "query";
	public static final String SORT_BY = "sortBy";
	public static final String PAGE = "page";
	public static final String ROWS = "rows";
	public static final String SORT_IN = "sortIn";
	public static final String STATUS = "status";

	
	/**
	 * @see co.Bookzio.global.misc.BaseFilter#getDate
	 **/
	public static volatile SingularAttribute<BaseFilter, DateFilter> date;
	
	/**
	 * @see co.Bookzio.global.misc.BaseFilter#getTimezone
	 **/
	public static volatile SingularAttribute<BaseFilter, String> timezone;
	
	/**
	 * @see co.Bookzio.global.misc.BaseFilter#getQuery
	 **/
	public static volatile SingularAttribute<BaseFilter, String> query;
	
	/**
	 * @see co.Bookzio.global.misc.BaseFilter#getSortBy
	 **/
	public static volatile SingularAttribute<BaseFilter, String> sortBy;
	
	/**
	 * @see co.Bookzio.global.misc.BaseFilter#getPage
	 **/
	public static volatile SingularAttribute<BaseFilter, Integer> page;
	
	/**
	 * @see co.Bookzio.global.misc.BaseFilter#getRows
	 **/
	public static volatile SingularAttribute<BaseFilter, Integer> rows;
	
	/**
	 * @see co.Bookzio.global.misc.BaseFilter#getSortIn
	 **/
	public static volatile SingularAttribute<BaseFilter, Direction> sortIn;
	
	/**
	 * @see co.Bookzio.global.misc.BaseFilter
	 **/
	public static volatile MappedSuperclassType<BaseFilter> class_;
	
	/**
	 * @see co.Bookzio.global.misc.BaseFilter#getStatus
	 **/
	public static volatile SingularAttribute<BaseFilter, EntityStatus[]> status;

}

