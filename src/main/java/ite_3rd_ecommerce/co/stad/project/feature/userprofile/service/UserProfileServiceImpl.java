package ite_3rd_ecommerce.co.stad.project.feature.userprofile.service;

import ite_3rd_ecommerce.co.stad.project.feature.userprofile.UserProfileMapper;
import ite_3rd_ecommerce.co.stad.project.feature.userprofile.dto.UserProfileResponse;
import ite_3rd_ecommerce.co.stad.project.security.KeycloakAdminProps;
import ite_3rd_ecommerce.co.stad.project.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Service;
import org.keycloak.admin.client.Keycloak;
@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {
    private final Keycloak keycloak;
    private final KeycloakAdminProps props;
    private final UserProfileMapper userProfileMapper;

    @Override
    public UserProfileResponse me() {
        // 1. Profile from Keycloak by userId
        String userId = SecurityUtils.extractUserId();
        UserRepresentation keycloakUser = keycloak.realm(props.getTargetRealm())
                .users()
                .get(userId)
                .toRepresentation();

        // 2. Profile from Database by userId
        return userProfileMapper.mapUserRepresentationToUserProfileResponse(keycloakUser);
    }
}
