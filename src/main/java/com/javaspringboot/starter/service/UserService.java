package com.javaspringboot.starter.service;

import com.javaspringboot.starter.model.response.UserModel;
import com.javaspringboot.starter.model.response.ResponseModel;
import com.javaspringboot.starter.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public ResponseModel<List<UserModel>> getEmployeeAll() {
        ResponseModel<List<UserModel>> result = new ResponseModel<>();
        try {
            List<UserModel> response = userRepository.getEmployeeAllData();
            result.setStatus(200);
            result.setDescription("Success");
            result.setData(response);
        } catch (Exception e) {
            log.error("Error fetching Employee All data", e);
            result.setStatus(500);
            result.setDescription("Failed to fetch Employee All data");
            result.setData(null);
        }
        return result;
    }

    public ResponseModel<UserModel> getEmployeeById(Long userId) {
        ResponseModel<UserModel> result = new ResponseModel();
        try {
            UserModel response = userRepository.getEmployeeByIdData(userId);
            if(response!=null){
                result.setStatus(200);
                result.setDescription("Success");
                result.setData(response);
            }else{
                result.setStatus(404);
                result.setDescription("Not Found");
                result.setData(response);
            }

        } catch (Exception e) {
            log.error("Error fetching Employee data", e);
            result.setStatus(500);
            result.setDescription("Failed to fetch Employee data");
            result.setData(null);
        }
        return result;
    }

    public ResponseModel<String> getEmployeeCreate(List<UserModel> userModels) {
        ResponseModel<String> result = new ResponseModel<>();
        for (int i = 0; i < userModels.size(); i++) {
            UserModel user = userModels.get(i);
            if (user.getName() == null || user.getName().isEmpty()) {
                result.setStatus(400);
                result.setDescription("Validation name at index " + i);
                result.setData(null);
                return result;
            }
            if (user.getUsername() == null || user.getUsername().isEmpty()) {
                result.setStatus(400);
                result.setDescription("Validation username at index " + i);
                result.setData(null);
                return result;
            }
            if (user.getEmail() == null || user.getEmail().isEmpty()) {
                result.setStatus(400);
                result.setDescription("Validation email at index " + i);
                result.setData(null);
                return result;
            }
        }
        try {
            this.userRepository.getEmployeeCreateData(userModels);
            result.setStatus(200);
            result.setDescription("Success");
            result.setData("Insert to Table users");
        } catch (Exception e) {
            log.error("Error inserting Employees data", e);
            result.setStatus(500);
            result.setDescription("Failed to insert Employees data");
            result.setData(null);
        }
        return result;
    }


    public ResponseModel<String> updateEmployeeById(Long userId, UserModel userModel) {
        ResponseModel<String> result = new ResponseModel<>();

        if(userModel.getName() == null || userModel.getName().isEmpty()){
            result.setStatus(400);
            result.setDescription("Validation name");
            result.setData(null);
            return result;
        }
        if(userModel.getUsername() == null || userModel.getUsername().isEmpty()){
            result.setStatus(400);
            result.setDescription("Validation username");
            result.setData(null);
            return result;
        }
        if(userModel.getEmail() == null || userModel.getEmail().isEmpty()){
            result.setStatus(400);
            result.setDescription("Validation email");
            result.setData(null);
            return result;
        }
        try {
            int response = this.userRepository.updateEmployeeData(userId, userModel);
            if(response == 0){
                result.setStatus(404);
                result.setDescription("Not Found");
                result.setData("Not Found");
            } else {
                result.setStatus(200);
                result.setDescription("Success");
                result.setData("Update data Table users");
            }
        } catch (Exception e) {
            log.error("Error updating Employees data", e);
            result.setStatus(500);
            result.setDescription("Failed to update Employees data");
            result.setData(null);
        }
        return result;
    }


    public ResponseModel<String> deleteEmployeeById(Long userId) {
        ResponseModel<String> result = new ResponseModel();
        try {
            int respongse = this.userRepository.deleteEmployeeData(userId);
            if(respongse==0){
                result.setStatus(404);
                result.setDescription("Not Found");
                result.setData("Not Found");
            }else{
                result.setStatus(200);
                result.setDescription("Success");
                result.setData("Delete user from Table users");
            }
        } catch (Exception e) {
            log.error("Error fetching Delete Employees data", e);
            result.setStatus(500);
            result.setDescription("Failed to fetch Delete Employees data");
            result.setData(null);
        }
        return result;
    }
}
