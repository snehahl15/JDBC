package com.xworkz.netflix.dto;

import lombok.*;

@Data
@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class NetflixDTO {
    private int id;
    private String movieName;
    private String genre;
    private String language;
    private double rating;

}
