package com.aluntis.tim_luna.kviz.exceptions;

import org.springframework.http.HttpStatus;

public class AccessDeniedException extends HttpException{
    
    public AccessDeniedException(){
        super(HttpStatus.FORBIDDEN, null);
    }
    
    public AccessDeniedException(Object data){
        super(HttpStatus.FORBIDDEN, data);
    }
}
