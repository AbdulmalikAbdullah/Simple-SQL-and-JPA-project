package org.example.sql_withjava.Validator;


import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Errors;
import org.example.sql_withjava.Model.Book;
import org.springframework.validation.Validator;

public class BookValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return Book.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Book book = (Book) target;

        if (book.getTitle().isEmpty()) {
            errors.rejectValue("price", "price.invalid", "Price must be greater than 0");
        }

        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "title", "title.empty", "Title is required");
    }

}
