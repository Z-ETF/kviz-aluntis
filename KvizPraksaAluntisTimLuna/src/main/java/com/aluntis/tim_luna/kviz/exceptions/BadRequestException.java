package com.aluntis.tim_luna.kviz.exceptions;

import org.springframework.http.HttpStatus;

public class BadRequestException extends HttpException{
    
    public BadRequestException(){
        super(HttpStatus.BAD_REQUEST, null);
    }
    
    public BadRequestException(Object data){
        super(HttpStatus.BAD_REQUEST, data);
    }
}
