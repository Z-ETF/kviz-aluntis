package com.aluntis.tim_luna.kviz.exceptions;

import org.springframework.http.HttpStatus;

public class UnauthorizedException extends HttpException{
    
    public UnauthorizedException() {
        super(HttpStatus.UNAUTHORIZED, null);
    }
    
    public UnauthorizedException(Object data) {
        super(HttpStatus.UNAUTHORIZED,data); //Statusni kod 401. KORISTI SE KOD AUTENTIFIKACIJE !!! Ne autorizacije !
    }
}
