//package com.example.Van.Mitra.entity;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//import jakarta.persistence.*;
//import lombok.*;
//import org.springframework.stereotype.Indexed;
//
//// Flutter → Controller  ⇄  DTO  ⇄  Service  ⇄  JpaRepository(CRUD Performer)  ⇄  Entity  ⇄  Database
//
//
//@Entity
//@Getter
//@Setter
//@NoArgsConstructor
//@Table(name = "reports")
//@ToString(exclude = "user")
//public class Report {
//
//    @Id
//   @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String imageUrl;
//    private double latitude;
//    private double longitude;
//    private String status;
//
//    @ManyToOne
//    @JoinColumn(name = "user_id") // this column present in report table
//    @JsonIgnore          // ⭐ very important
//    private User user;
//}
//
