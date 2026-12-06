package com.example.event.demo.kafka.controller;

import java.io.IOException;
import java.util.HashMap;

import javax.jws.soap.SOAPBinding.Use;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.event.demo.kafka.dto.DtoUsers;
import com.example.event.demo.kafka.model.User;
import com.example.event.demo.kafka.response.ResponseData;
import com.example.event.demo.kafka.service.ServiceUsersImpl;

@RestController
@RequestMapping("/api")
public class ControllersUsers {

    private ServiceUsersImpl serviceUsers;

    public ControllersUsers(ServiceUsersImpl serviceUsers) {
        this.serviceUsers = serviceUsers;
    }

    @RequestMapping(value = "/user", method = RequestMethod.POST)
    public ResponseData createUsers(@RequestBody DtoUsers reqUsers) throws IOException {

        ResponseData responseData = new ResponseData();
        try {

            if (reqUsers.getName() == null || reqUsers.getName().trim().isEmpty() ||
                    reqUsers.getStatus() == null || reqUsers.getStatus().trim().isEmpty() ||
                    reqUsers.getType() == null || reqUsers.getType().trim().isEmpty()) {

                responseData.setError(true);
                responseData.setMessage("Cannot be empty (!)");
                responseData.setStatus("400");
                responseData.setData(null);
                return responseData;
            }

            User users = new User();
            users.setName(reqUsers.getName());
            users.setStatus(reqUsers.getStatus());
            users.setTyp(reqUsers.getType());

            User savedUsers = serviceUsers.createUsers(users);

            HashMap<String, Object> data = new HashMap<>();
            data.put("id", savedUsers.getId());
            data.put("name", savedUsers.getName());
            data.put("status", savedUsers.getTyp());

            responseData.setError(false);
            responseData.setMessage("succes create");
            responseData.setStatus("200");
            responseData.setData(data);

            return responseData;

        } catch (IllegalArgumentException e) {
            // TODO: handle exception
            responseData.setError(true);
            responseData.setMessage(e.getMessage());
            responseData.setStatus("409");
            responseData.setData(null);
        }

        return responseData;

    }

    @RequestMapping(value = "/update/user/{id}", method = RequestMethod.POST)
    public ResponseData updateUsers(@PathVariable("id") Long id, @RequestBody DtoUsers reqUsers) throws IOException {

        ResponseData responseData = new ResponseData();

        try {

            if (reqUsers.getName() != null || reqUsers.getName().trim().isEmpty()) {

                responseData.setError(true);
                responseData.setMessage("can't updated by users (!)");
                responseData.setStatus("400");
                responseData.setData(null);

            }

            User uptUsers = new User();
            uptUsers.setId(id);
            uptUsers.setName(reqUsers.getName());
            uptUsers.setStatus(reqUsers.getStatus());
            uptUsers.setTyp(reqUsers.getType());

            System.out.println("Name :: " + uptUsers.getName());
            User saveUptUsers = serviceUsers.updateUsers(uptUsers.getId(), uptUsers);

            HashMap<String, Object> data = new HashMap<>();
            data.put("id", saveUptUsers.getId());
            data.put("name", saveUptUsers.getName());
            data.put("status", saveUptUsers.getStatus());
            data.put("type", saveUptUsers.getTyp());

            responseData.setError(false);
            responseData.setMessage("Succesfuly update (!)");
            responseData.setStatus("200");
            responseData.setData(data);

            return responseData;

        } catch (IllegalArgumentException e) {
            // TODO: handle exception
            responseData.setError(true);
            responseData.setMessage(e.getMessage());
            responseData.setStatus("409");
            responseData.setData(null);
        }
        return responseData;

    }

}
