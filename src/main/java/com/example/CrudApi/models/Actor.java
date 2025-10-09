package com.example.CrudApi.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;


@Entity(name="actor")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
public class Actor {
@Id
@GeneratedValue(strategy= GenerationType.IDENTITY)
private int id;
@NotNull
@NotBlank(message = "First name is required")
@Column(length=100)
private String firstName;
@NotNull
@NotBlank(message = "Last name is required")
@Column(length=100)
private String lastName;
@NotNull(message = "Gender is required")
@Enumerated(EnumType.STRING)
private Gender gender;
}
