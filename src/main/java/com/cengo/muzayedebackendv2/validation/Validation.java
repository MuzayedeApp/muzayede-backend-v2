package com.cengo.muzayedebackendv2.validation;



public interface Validation<T extends ValidationContext> {
    void validate(T context);
}
