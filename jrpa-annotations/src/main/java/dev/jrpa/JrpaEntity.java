package dev.jrpa;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.TYPE)
public @interface JrpaEntity {

	@Retention(RetentionPolicy.SOURCE)
	@Target(ElementType.FIELD)
	@interface Id {

	}

	@Retention(RetentionPolicy.SOURCE)
	@Target(ElementType.FIELD)
	@interface Version {

	}

}
