package com.final_exam_javaweb.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDate;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "working_management")
public class working_management {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "manage_id", columnDefinition = "int(10)")
    private int id ;
    @Column(name = "working_name", columnDefinition = "varchar(100)",unique = true,nullable = false)
    @NotBlank(message = "Input Something")
    private String workingName;
    @Column(name = "person_name", columnDefinition = "varchar(50)",nullable = false)
    @NotBlank(message = "Input Something")
    private String personName;
    @Column(name = "start_date", nullable = false)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;
    @Column(name = "duration", nullable = false)
    @NotNull(message = "Input Something")
    @DecimalMin(value = "0", message = "more than 0")
    private Float duration;
    @Column(name = "duration_unit", nullable = false)
    @NotBlank(message = "Input Something")
    private String durationUnit;
    @Column(name = "working_description", nullable = false)
    @NotBlank(message = "Input Something")
    private String workingDescription;
    @Column(name = "working_process",columnDefinition = "varchar(50)",nullable = false)
    @NotBlank(message = "Input Something")
    private String workingProcess;
    @Column(name = "working_image")
    private String workingImage;
    @Column(name = "status", columnDefinition = "tinyint(1)")
    private boolean status;
}
