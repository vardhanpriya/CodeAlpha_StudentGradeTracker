package com.studentgradetracker.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CommonResponse {
    private String status;
    private String message;
    private String responseCd;

    public static CommonResponse buildCommonResponse(String status,String message , String  responseCd){
        CommonResponse response = new CommonResponse();
        response.setStatus(status);
        response.setMessage(message);
        response.setResponseCd(responseCd);
        return  response;
    }

}
