package com.example.cruddb.exception;

public class crudNotFound extends  RuntimeException{
    public crudNotFound(String text){
        super(text);
    }
}