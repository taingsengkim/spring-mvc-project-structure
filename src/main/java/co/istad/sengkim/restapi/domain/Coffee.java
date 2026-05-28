package co.istad.sengkim.restapi.domain;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Coffee {
    private Integer id;
    private String name;
    private String description;
    private Double price;
}
