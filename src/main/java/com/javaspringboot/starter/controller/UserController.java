package com.javaspringboot.starter.controller;

import com.javaspringboot.starter.model.response.UserModel;
import com.javaspringboot.starter.model.response.ResponseModel;
import com.javaspringboot.starter.service.UserService;
import org.apache.catalina.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class UserController {
    private UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public ResponseModel<List<UserModel>> getEmployeeAllInfo(){
        return this.userService.getEmployeeAll();
    }

    @GetMapping("/users/{userId}")
    public ResponseModel<UserModel> getEmployeeByIdInfo(@PathVariable(name= "userId") Long userId){
        return this.userService.getEmployeeById(userId);
    }

    @PostMapping("/users")
    public ResponseModel<String> getEmployeeByIdInfo(
            @RequestBody List<UserModel> userModel
    ){
        return this.userService.getEmployeeCreate(userModel);
    }

    @PutMapping("/users/{userId}")
    public ResponseModel<String> updateEmployeeByIdInfo(
            @PathVariable(name= "userId") Long userId,
            @RequestBody UserModel userModel
            ){
        return this.userService.updateEmployeeById(userId,userModel);
    }
    @DeleteMapping("/users/{userId}")
    public ResponseModel<String> deleteEmployeeByIdInfo(@PathVariable(name= "userId") Long userId){
        return this.userService.deleteEmployeeById(userId);
    }
}
