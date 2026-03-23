package com.example.bai6.model;

import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
public class Account {
    private int id;
    private String loginName;
    private String password;
    private String displayName;
    private Set<Role> roles = new HashSet<>();
}
