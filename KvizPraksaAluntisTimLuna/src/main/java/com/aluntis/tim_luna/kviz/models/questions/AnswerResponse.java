package com.aluntis.tim_luna.kviz.models.questions;

import lombok.Data;

@Data
public class AnswerResponse<T> {
    
    private Boolean isCorrect;
    private T tacanOdgovor;
    private Integer score;
}
