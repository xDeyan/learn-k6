package bg.dyurukov.learnk6.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import static jakarta.persistence.GenerationType.SEQUENCE;
import static lombok.AccessLevel.PRIVATE;
import static lombok.AccessLevel.PROTECTED;

@Entity
@Getter
@Setter
@AllArgsConstructor
@FieldDefaults(level = PRIVATE)
@NoArgsConstructor(access = PROTECTED)
public class Customer {

    @Id
    @GeneratedValue(strategy = SEQUENCE)
    Long id;

    @NotNull
    String firstName;

    @NotNull
    String lastName;
}
