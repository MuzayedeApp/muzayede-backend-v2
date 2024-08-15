package com.cengo.muzayedebackendv2.exception;

import com.cengo.muzayedebackendv2.exception.base.BaseException;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import org.springframework.http.HttpStatus;

public class BidConflictException extends BaseException {
    public BidConflictException() {
        super(HttpStatus.CONFLICT, ErrorMessage.BID_CONFLICT);
    }
}
