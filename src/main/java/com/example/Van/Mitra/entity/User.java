package com.example.Van.Mitra.entity;//package com.example.Van.Mitra.entity;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//import jakarta.annotation.Nullable;
//import jakarta.persistence.*;
//import lombok.*;
//
//import java.util.List;
//
//@Entity

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

////@Getter
////@Setter
////@NoArgsConstructor
//@Data
//@Table(name = "users")
//@ToString(exclude = "reports")
//@EqualsAndHashCode(onlyExplicitlyIncluded = true)
//public class User {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @EqualsAndHashCode.Include
//
//    private Long id;
//
//    @Column(nullable = false)
//    private String firstName;
//
//    private String lastName;
//
//    @Column(nullable = false)
//    private String phone;
//
//    @Column(nullable = false, unique = true)
//    private String emailId;
//
//    private String role = "USER";
//
//    private boolean approved = false;
//
//    @OneToMany(mappedBy = "user")
//    @JsonIgnore
//    private List<Report> reports;
//}

@Data
@Entity
 @Table(name = "users")
@Setter
@Getter
public class User{

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;

    String name;

    @Column(nullable = true,unique = true)
    String emailId;
    @Column(nullable = true,unique = true)
    String phone;
    String role = "USER";
    boolean enabled = false; // can log in ?

    boolean verified = false; // identity Verified ?
}

/*
*  1. @GeneratedValue(strategy = GenerationType.AUTO)// hibernate itself genertae id -> not good\\\\
      -- change according to database like sql,postgreySQl -> id may be id,sequence, table
*
* 2.@GeneratedValue(strategy = GenerationType.IDENTITY) // databse(MySQL) genereta id

* */