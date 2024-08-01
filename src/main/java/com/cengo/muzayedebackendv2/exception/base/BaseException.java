package com.cengo.muzayedebackendv2.exception.base;

import com.cengo.muzayedebackendv2.exception.message.BaseErrorMessage;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@RequiredArgsConstructor
@Getter
@Setter
@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class BaseException extends RuntimeException {

    private final HttpStatus httpStatus;
    private final BaseErrorMessage baseErrorMessage;

}
