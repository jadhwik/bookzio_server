package co.Bookzio.application.entity;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(User.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class User_ extends co.Bookzio.global.entity.AbstractTransactionalEntity_ {

	public static final String PINCODE = "pincode";
	public static final String PHONE_NUMBER = "phoneNumber";
	public static final String ADDRESS = "address";
	public static final String CITY = "city";
	public static final String INITIATED_BY_ID = "initiatedById";
	public static final String NAME = "name";
	public static final String STATE = "state";
	public static final String EMAIL = "email";

	
	/**
	 * @see co.Bookzio.application.entity.User#pincode
	 **/
	public static volatile SingularAttribute<User, String> pincode;
	
	/**
	 * @see co.Bookzio.application.entity.User#phoneNumber
	 **/
	public static volatile SingularAttribute<User, String> phoneNumber;
	
	/**
	 * @see co.Bookzio.application.entity.User#address
	 **/
	public static volatile SingularAttribute<User, String> address;
	
	/**
	 * @see co.Bookzio.application.entity.User#city
	 **/
	public static volatile SingularAttribute<User, String> city;
	
	/**
	 * @see co.Bookzio.application.entity.User#initiatedById
	 **/
	public static volatile SingularAttribute<User, String> initiatedById;
	
	/**
	 * @see co.Bookzio.application.entity.User#name
	 **/
	public static volatile SingularAttribute<User, String> name;
	
	/**
	 * @see co.Bookzio.application.entity.User#state
	 **/
	public static volatile SingularAttribute<User, String> state;
	
	/**
	 * @see co.Bookzio.application.entity.User
	 **/
	public static volatile EntityType<User> class_;
	
	/**
	 * @see co.Bookzio.application.entity.User#email
	 **/
	public static volatile SingularAttribute<User, String> email;

}

