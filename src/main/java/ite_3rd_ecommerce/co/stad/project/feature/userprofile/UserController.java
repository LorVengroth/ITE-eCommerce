package ite_3rd_ecommerce.co.stad.project.feature.userprofile;


import ite_3rd_ecommerce.co.stad.project.feature.userprofile.dto.UserProfileResponse;
import ite_3rd_ecommerce.co.stad.project.feature.userprofile.service.UserProfileService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user-profiles")
@RequiredArgsConstructor
public class UserController {

    private final UserProfileService userProfileService;

    @GetMapping("/me")
    public UserProfileResponse me() {
        return userProfileService.me();
    }

}