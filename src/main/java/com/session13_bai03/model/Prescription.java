package com.session13_bai03.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.relational.core.mapping.Table;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "prescriptions")
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "prescription",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<PrescriptionDetail> details;

//    public void addDetail(PrescriptionDetail detail){
//        details.add(detail);
//        detail.setPrescription(this);
//    }
//
//    public void removeDetail(PrescriptionDetail detail){
//        details.remove(detail);
//        detail.setPrescription(null);
//    }
}
