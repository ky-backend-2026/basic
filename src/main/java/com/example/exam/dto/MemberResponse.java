package com.example.exam.dto;
import java.time.LocalDate;
public record MemberResponse (

    Long id,
    String name,
    String email,
    LocalDate createdAt
){

}
