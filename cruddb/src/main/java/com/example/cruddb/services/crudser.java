
package com.example.cruddb.services;

import java.security.Key;
import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.cruddb.entity.Cruden;
import com.example.cruddb.repository.crudrep;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class crudser {
    @Value("$(secret)")
    private String secret;
    @Value("$(exp)")
    private long exp;
    
    @Autowired
    crudrep crep;

    public Cruden saveData(Cruden data){
        return crep.save(data);
    }
    
    public List<Cruden> getAllData(){
        return crep.findAll();
    }

    public Cruden getUserDetails(int id){
        return crep.findById(id).orElseThrow(()->
        new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
    }

    public Cruden updatedatabase(int id,Cruden data){
        Cruden viewData=crep.findById(id).orElseThrow(()->
        new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));   

        viewData.setRollno(data.getRollno());
        viewData.setName(data.getName());
        viewData.setDept(data.getDept());
        viewData.setSalary(data.getSalary());
        viewData.setId(data.getId());
        viewData.setGender(data.getGender());

        return crep.save(viewData);
    }
    public Cruden getDelete(int id){
        Cruden cru=crep.findById(id).orElseThrow(()->
        new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
        crep.delete(cru);
        return cru;
        
    }
    public String genarateToken(String email){
        return Jwts.builder().subject(email).issuedAt(new Date(exp)).expiration(new Date(System.currentTimeMillis()+exp)).signWith(getKeys())
          .compact();
    }
    private Key getKeys(){
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

}