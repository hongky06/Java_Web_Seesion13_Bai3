package com.example.Session13_baitap03.entity;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "prescriptions")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(
            mappedBy = "prescription", // liên kết với field bên PrescriptionDetail
            cascade = CascadeType.ALL, // save/xóa detail tự động
            fetch = FetchType.LAZY,    // load khi cần
            orphanRemoval = true       // xóa detail nếu bị remove khỏi list
    )
    private List<PrescriptionDetail> details;

}