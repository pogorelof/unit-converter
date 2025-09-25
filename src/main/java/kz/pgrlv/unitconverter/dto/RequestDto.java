package kz.pgrlv.unitconverter.dto;

import lombok.Data;

@Data
public class RequestDto {

    private String from;
    private String to;
    private Double value;
}
