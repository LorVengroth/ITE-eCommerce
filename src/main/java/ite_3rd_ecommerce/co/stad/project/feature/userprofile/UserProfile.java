package ite_3rd_ecommerce.co.stad.project.feature.userprofile;



import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "user_profiles")
public class UserProfile {
    @Id
    private String userId; // From Keycloak
    private String gender;
    private String biography;
    private String address;
    private String profilePicture;
}