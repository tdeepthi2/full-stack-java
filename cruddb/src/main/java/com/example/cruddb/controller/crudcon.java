package com.example.cruddb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.cruddb.entity.Cruden;
import com.example.cruddb.services.crudser;

import jakarta.validation.Valid;

@RestController
public class crudcon {
    
    @Autowired
    crudser crser;
    
    @PostMapping("/postData")
    public Cruden saveData(@Valid @RequestBody Cruden data){
        return crser.saveData(data);
    }
    
    @GetMapping("/get")
        public List<Cruden> getData(){
            return crser.getAllData();
        }

    @GetMapping("/getData/{id}")
    public Cruden getUser(@PathVariable int id){
        return crser.getUserDetails(id);
    }
    
    @GetMapping("/get/{id}")
    public ResponseEntity<?> getUserData(@PathVariable int id){
        try{
            Cruden getData=crser.getUserDetails(id);
            return ResponseEntity.ok(getData);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
    } 
    
    @PutMapping("get/{id}")
    public Cruden updateData(@PathVariable int id,@RequestBody Cruden data){
        return crser.updatedatabase(id,data);
    }

    @DeleteMapping("/get/{id}")
    public ResponseEntity<?> getDeleteData(@PathVariable int id){
        try{
            Cruden getData=crser.getDelete(id);
            return ResponseEntity.status(HttpStatus.OK).body(getData);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
    }
    @PostMapping("/get/gmail")
    public String generateToken(@RequestParam("mail") String gmail) {

        //TODO: process POST request
        
        return crser.genarateToken(gmail);
    }
    
    
}