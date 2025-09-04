package com.javaspringboot.starter.repository.implement;

import com.javaspringboot.starter.model.response.UserModel;
import com.javaspringboot.starter.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Repository
public class UserRepositoryImp implements UserRepository {
    private final JdbcTemplate jdbcTemplate;

    public UserRepositoryImp(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<UserModel> getEmployeeAllData() {
        String sql = """
            SELECT id, name, username, email, phone, website
            FROM users
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            UserModel userModel = new UserModel();
            userModel.setId(rs.getLong("id"));
            userModel.setName(rs.getString("name"));
            userModel.setUsername(rs.getString("username"));
            userModel.setEmail(rs.getString("email"));
            userModel.setPhone(rs.getString("phone"));
            userModel.setWebsite(rs.getString("website"));
            return userModel;
        });
    }

    @Override
    public UserModel getEmployeeByIdData(Long id) {
        List<Object> paramList = new ArrayList<>();
        paramList.add(id);

        String sql = """
        SELECT id, name, username, email, phone, website
        FROM users
        WHERE id = ?
    """;
        try {
            return jdbcTemplate.queryForObject(
                    sql,
                    paramList.toArray(),
                    (rs, rowNum) -> {
                        UserModel userModel = new UserModel();
                        userModel.setId(rs.getLong("id"));
                        userModel.setName(rs.getString("name"));
                        userModel.setUsername(rs.getString("username"));
                        userModel.setEmail(rs.getString("email"));
                        userModel.setPhone(rs.getString("phone"));
                        userModel.setWebsite(rs.getString("website"));
                        return userModel;
                    }
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public void getEmployeeCreateData(List<UserModel> userModels) {
        String sql = """
        INSERT INTO users (id, name, username, email, phone, website)
        VALUES (?, ?, ?, ?, ?, ?)
    """;
        for (UserModel user : userModels) {
            List<Object> paramList = new ArrayList<>();
            paramList.add(user.getId());
            paramList.add(user.getName());
            paramList.add(user.getUsername());
            paramList.add(user.getEmail());
            paramList.add(user.getPhone());
            paramList.add(user.getWebsite());

            jdbcTemplate.update(sql, paramList.toArray());
        }
    }

    @Override
    public int updateEmployeeData(Long userId, UserModel userModel) {
        StringBuilder sql = new StringBuilder("UPDATE users SET ");
        List<Object> paramList = new ArrayList<>();

        if(userModel.getName() != null && !userModel.getName().isEmpty()){
            sql.append("name = ?, ");
            paramList.add(userModel.getName());
        }
        if(userModel.getUsername() != null && !userModel.getUsername().isEmpty()){
            sql.append("username = ?, ");
            paramList.add(userModel.getUsername());
        }
        if(userModel.getEmail() != null && !userModel.getEmail().isEmpty()){
            sql.append("email = ?, ");
            paramList.add(userModel.getEmail());
        }
        if(userModel.getPhone() != null && !userModel.getPhone().isEmpty()){
            sql.append("phone = ?, ");
            paramList.add(userModel.getPhone());
        }
        if(userModel.getWebsite() != null && !userModel.getWebsite().isEmpty()){
            sql.append("website = ?, ");
            paramList.add(userModel.getWebsite());
        }
        if(paramList.isEmpty()){
            return 0;
        }
        sql.setLength(sql.length() - 2);
        sql.append(" WHERE id = ?");
        paramList.add(userId);

        int row = jdbcTemplate.update(sql.toString(), paramList.toArray());
        return row;
    }

    @Override
    public int deleteEmployeeData(Long userId) {
        String sql = """
        DELETE FROM users WHERE id = ?
         """;
        int row = jdbcTemplate.update(sql, userId);
        return row;
    }
}
