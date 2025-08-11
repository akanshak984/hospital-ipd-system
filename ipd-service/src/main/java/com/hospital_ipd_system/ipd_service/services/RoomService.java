package com.hospital_ipd_system.ipd_service.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class RoomService {
    private final RestTemplate restTemplate;
    private final String baseUrl = "http://localhost:8082/rooms";

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    public RoomService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public int GetRoomCharges(int roomId) throws JsonProcessingException {
        String response = restTemplate.getForObject(baseUrl+"/"+roomId, String.class);
        Map<String, Object> responseMap = objectMapper.readValue(response, Map.class);

        // {"id":3,"roomNumber":"H101","chargesPerDay":1200,"available":null}
        return (int) responseMap.get("chargesPerDay");
    }

    public String allocateRoom(int roomId){
        return restTemplate.patchForObject(baseUrl+"/"+roomId+"/allocate", null, String.class);
    }

    public String deallocateRoom(int roomId){
        return restTemplate.patchForObject(baseUrl+"/"+roomId+"/deallocate", null, String.class);
    }
}
