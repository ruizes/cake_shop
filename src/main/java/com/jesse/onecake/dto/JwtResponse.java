package com.jesse.onecake.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class JwtResponse implements Serializable {

    private static final long serialVersionUID = -8091879091924046844L;

    private String token;
    private String username;
    private String userGroup;
    private String name;

    public JwtResponse(String token, String username, String userGroup, String name) {
        this.token = token;
        this.username = username;
        this.userGroup = userGroup;
        this.name = name;
    }

}
