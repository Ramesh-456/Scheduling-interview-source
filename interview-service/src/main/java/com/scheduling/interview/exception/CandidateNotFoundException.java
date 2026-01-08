package com.scheduling.interview.exception;

import com.scheduling.interview.exceptions.BaseException;

public class CandidateNotFoundException extends BaseException{

    public CandidateNotFoundException(String message){
        super(message);
    }

}
