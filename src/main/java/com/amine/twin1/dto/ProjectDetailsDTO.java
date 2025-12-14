package com.amine.twin1.dto;

import jakarta.persistence.Id;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProjectDetailsDTO {
    private String projectId ;

    private String technologie ;
    private String dateDebut;
}


//✔ Use Unidirectional when:
//
//        You don’t need reverse navigation
//
//        Simple domain model
//
//        No need to fetch children from parent easily
//
//        ✔ Use Bidirectional when:
//
//        You want to navigate both ways
//
//        You want optimized queries (no join table)
//
//        You use JSON serialization (careful with infinite loops → use @JsonManagedReference / @JsonBackReference)

///////////////////////////////////////bidrectionnelle example:///////////////////////////////////////////////////////////////////
//@Entity
//public class Question {
//
//    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String content;
//
//    @ManyToOne
//    @JoinColumn(name = "test_id")  // foreign key column
//    private Test test;
//}
/////////// the one that starts is joincolum the other one is mapped by
//@Entity
//public class Test {
//
//    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String title;
//
//    @OneToMany(mappedBy = "test", cascade = CascadeType.ALL)
//    private List<Question> questions;
//}


///////////////////////////////////////////////////////////unidirectionnelle exemple //////////////////
//the one that starts is the one that gets the onetomany
//@Entity
//public class Test {
//
//    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String title;
//
//    @OneToMany
//    private List<Question> questions; // Test → Question
//}

//@Entity
//public class Question {
//
//    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String content;
//}

