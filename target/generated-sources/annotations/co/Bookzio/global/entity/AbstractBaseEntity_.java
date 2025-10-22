package co.Bookzio.global.entity;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.MappedSuperclassType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(AbstractBaseEntity.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class AbstractBaseEntity_ {

	public static final String ID = "id";
	public static final String VERSION = "version";

	
	/**
	 * @see co.Bookzio.global.entity.AbstractBaseEntity#id
	 **/
	public static volatile SingularAttribute<AbstractBaseEntity, Long> id;
	
	/**
	 * @see co.Bookzio.global.entity.AbstractBaseEntity
	 **/
	public static volatile MappedSuperclassType<AbstractBaseEntity> class_;
	
	/**
	 * @see co.Bookzio.global.entity.AbstractBaseEntity#version
	 **/
	public static volatile SingularAttribute<AbstractBaseEntity, Long> version;

}

