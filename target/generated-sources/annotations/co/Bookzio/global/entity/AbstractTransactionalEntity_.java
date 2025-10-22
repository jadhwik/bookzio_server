package co.Bookzio.global.entity;

import co.Bookzio.global.enums.EntityStatus;
import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.MappedSuperclassType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.LocalDateTime;

@StaticMetamodel(AbstractTransactionalEntity.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class AbstractTransactionalEntity_ extends co.Bookzio.global.entity.AbstractBaseEntity_ {

	public static final String UPDATED_ON = "updatedOn";
	public static final String CREATED_ON = "createdOn";
	public static final String STATUS = "status";

	
	/**
	 * @see co.Bookzio.global.entity.AbstractTransactionalEntity#updatedOn
	 **/
	public static volatile SingularAttribute<AbstractTransactionalEntity, LocalDateTime> updatedOn;
	
	/**
	 * @see co.Bookzio.global.entity.AbstractTransactionalEntity
	 **/
	public static volatile MappedSuperclassType<AbstractTransactionalEntity> class_;
	
	/**
	 * @see co.Bookzio.global.entity.AbstractTransactionalEntity#createdOn
	 **/
	public static volatile SingularAttribute<AbstractTransactionalEntity, LocalDateTime> createdOn;
	
	/**
	 * @see co.Bookzio.global.entity.AbstractTransactionalEntity#status
	 **/
	public static volatile SingularAttribute<AbstractTransactionalEntity, EntityStatus> status;

}

