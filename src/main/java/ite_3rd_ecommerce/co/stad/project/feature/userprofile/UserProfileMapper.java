package ite_3rd_ecommerce.co.stad.project.feature.userprofile;

import ite_3rd_ecommerce.co.stad.project.feature.userprofile.dto.UserProfileResponse;
import org.keycloak.representations.idm.UserRepresentation;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper( componentModel = "spring")
public class UserProfileMapper {
    public UserProfileResponse mapUserRepresentationToUserProfileResponse(UserRepresentation userRepresentation){
        return UserProfileResponse.builder()
                .userId(userRepresentation.getId())
                .username(userRepresentation.getUsername())
                .email(userRepresentation.getEmail())
                .firstName(userRepresentation.getFirstName())
                .lastName(userRepresentation.getLastName())
                .phoneNumber(userRepresentation.getAttributes().get("phoneNumber").getFirst())
                .build();
    }

}
