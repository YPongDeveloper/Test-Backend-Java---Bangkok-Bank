package com.javaspringboot.starter.model.response;

import lombok.Data;

@Data
public class UserModel {
    private Long id;
    private String name;
    private String username;
    private String email;
    private String phone;
    private String website;
}
