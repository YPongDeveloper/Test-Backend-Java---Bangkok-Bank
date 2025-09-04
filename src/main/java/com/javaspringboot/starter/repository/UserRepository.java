package com.javaspringboot.starter.repository;

import com.javaspringboot.starter.model.response.UserModel;

import java.util.List;

public interface UserRepository {
    List<UserModel> getEmployeeAllData();

    UserModel getEmployeeByIdData(Long id);

    void getEmployeeCreateData(List<UserModel> userModel);

    int updateEmployeeData(Long userId, UserModel userModel);

    int deleteEmployeeData(Long userId);
}
