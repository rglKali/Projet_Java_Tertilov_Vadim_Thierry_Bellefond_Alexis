package org.formation.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
public class Agency {

    @Id
    private String id;
    private LocalDate creationDate;
    @OneToOne(cascade = CascadeType.ALL)
    private Manager manager;

    public Agency(String id, LocalDate creationDate, Manager manager) {
        this.id = id;
        this.creationDate = creationDate;
        this.manager = manager;
    }
}
