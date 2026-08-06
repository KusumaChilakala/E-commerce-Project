package E_commerce.Amazon.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.*;


@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Address
{
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String houseNumber;

    private String street;

    private String city;

    private String state;

    private String country;

    private String zipCode;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;




}
