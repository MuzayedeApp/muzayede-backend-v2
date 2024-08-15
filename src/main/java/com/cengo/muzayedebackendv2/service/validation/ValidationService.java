package com.cengo.muzayedebackendv2.service.validation;

import com.cengo.muzayedebackendv2.exception.base.BaseException;

public abstract class ValidationService {

    protected final void check(Boolean constraint, BaseException exception) {
        if(!constraint) throw exception;
    }
}
