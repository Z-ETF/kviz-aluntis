package com.aluntis.tim_luna.kviz.models.questions;

import lombok.Data;

@Data
public class AnswerResponse {
    
    private Boolean isCorrect;
    private Integer score;
}
