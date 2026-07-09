package ite_3rd_ecommerce.co.stad.project.feature.auth;

import ite_3rd_ecommerce.co.stad.project.feature.auth.dto.RegisterRequest;
import ite_3rd_ecommerce.co.stad.project.feature.auth.dto.RegisterResponse;

public interface AuthService {
    RegisterResponse register(RegisterRequest registerRequest);
}