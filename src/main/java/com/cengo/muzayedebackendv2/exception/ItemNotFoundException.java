package com.cengo.muzayedebackendv2.exception;


import com.cengo.muzayedebackendv2.exception.base.BaseException;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import org.springframework.http.HttpStatus;

public class ItemNotFoundException extends BaseException {

    public ItemNotFoundException() {
        super(HttpStatus.NOT_FOUND, ErrorMessage.ITEM_NOT_FOUND);
    }

}
