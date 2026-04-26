package org.example.events.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;


@Data
@AllArgsConstructor
public class Event {
    private Integer id;
    private String description;
    private Integer capacity;
//    @JsonFormat(pattern = "yyyy-mm-dd")
    private LocalDate startDate;
    private LocalDate endDate;
}
