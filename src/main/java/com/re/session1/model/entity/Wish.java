package com.re.session1.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "wish")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Wish {

    @Id
    private String id;
    private String name;
}
