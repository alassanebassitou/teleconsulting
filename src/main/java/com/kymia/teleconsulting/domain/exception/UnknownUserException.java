package com.kymia.teleconsulting.domain.exception;

import org.hibernate.metamodel.mapping.ordering.ast.FunctionExpression;

public class UnknownUserException extends FunctionExpression {

  private final  static Integer INCORRECT_USER_OR_PASSWORD = 15;
  private final  static Integer UNKNOWN_USER = 15;

    public UnknownUserException(String message) {
        super(message, INCORRECT_USER_OR_PASSWORD);
    }

    public UnknownUserException(String author, String email){
      super(author, UNKNOWN_USER);
    }
}
