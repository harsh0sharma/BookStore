package com.bookstore.service;

import com.bookstore.dto.UserDTOs;
import com.bookstore.entity.Address;
import com.bookstore.entity.User;
import com.bookstore.exception.BadRequestException;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserDTOs.UserProfileDTO getUserProfile(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
        return mapToUserProfileDTO(user);
    }

    @Transactional
    public UserDTOs.UserProfileDTO updateProfile(UUID userId, UserDTOs.UpdateProfileRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhone(request.getPhone());

        user = userRepository.save(user);
        return mapToUserProfileDTO(user);
    }

    @Transactional
    public void changePassword(UUID userId, UserDTOs.ChangePasswordRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        // Verify current password
        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPasswordHash())) {
            throw new BadRequestException("Current password is incorrect");
        }

        // Verify new password and confirm password match
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new BadRequestException("New password and confirm password do not match");
        }

        // Update password
        user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    public UserDTOs.AddressesResponse getAddresses(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        List<UserDTOs.AddressDTO> addresses = user.getAddresses().stream()
                .map(this::mapToAddressDTO)
                .collect(Collectors.toList());

        return UserDTOs.AddressesResponse.builder()
                .addresses(addresses)
                .build();
    }

    @Transactional
    public UserDTOs.AddressDTO addAddress(UUID userId, UserDTOs.AddressRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        // If this is set as default, unset other default addresses of the same type
        if (Boolean.TRUE.equals(request.getIsDefault())) {
            user.getAddresses().stream()
                    .filter(addr -> addr.getAddressType().name().equals(request.getAddressType()))
                    .forEach(addr -> addr.setIsDefault(false));
        }

        Address address = Address.builder()
                .user(user)
                .addressType(Address.AddressType.valueOf(request.getAddressType()))
                .fullName(request.getFullName())
                .phone(request.getPhone())
                .addressLine1(request.getAddressLine1())
                .addressLine2(request.getAddressLine2())
                .city(request.getCity())
                .state(request.getState())
                .postalCode(request.getPostalCode())
                .country(request.getCountry())
                .isDefault(request.getIsDefault() != null ? request.getIsDefault() : false)
                .build();

        user.getAddresses().add(address);
        user = userRepository.save(user);

        // Find the newly added address
        Address savedAddress = user.getAddresses().stream()
                .filter(addr -> addr.getAddressLine1().equals(request.getAddressLine1()) &&
                               addr.getCity().equals(request.getCity()))
                .findFirst()
                .orElseThrow(() -> new BadRequestException("Failed to save address"));

        return mapToAddressDTO(savedAddress);
    }

    @Transactional
    public UserDTOs.AddressDTO updateAddress(UUID userId, Long addressId, UserDTOs.AddressRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        Address address = user.getAddresses().stream()
                .filter(addr -> addr.getId().equals(addressId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Address", "id", addressId));

        // If this is set as default, unset other default addresses of the same type
        if (Boolean.TRUE.equals(request.getIsDefault())) {
            user.getAddresses().stream()
                    .filter(addr -> !addr.getId().equals(addressId) && 
                                   addr.getAddressType().name().equals(request.getAddressType()))
                    .forEach(addr -> addr.setIsDefault(false));
        }

        address.setAddressType(Address.AddressType.valueOf(request.getAddressType()));
        address.setFullName(request.getFullName());
        address.setPhone(request.getPhone());
        address.setAddressLine1(request.getAddressLine1());
        address.setAddressLine2(request.getAddressLine2());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPostalCode(request.getPostalCode());
        address.setCountry(request.getCountry());
        address.setIsDefault(request.getIsDefault() != null ? request.getIsDefault() : false);

        userRepository.save(user);
        return mapToAddressDTO(address);
    }

    @Transactional
    public void deleteAddress(UUID userId, Long addressId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        Address address = user.getAddresses().stream()
                .filter(addr -> addr.getId().equals(addressId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Address", "id", addressId));

        user.getAddresses().remove(address);
        userRepository.save(user);
    }

    private UserDTOs.UserProfileDTO mapToUserProfileDTO(User user) {
        return UserDTOs.UserProfileDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .phone(user.getPhone())
                .role(user.getRole().name())
                .isActive(user.getIsActive())
                .emailVerified(user.getEmailVerified())
                .createdAt(user.getCreatedAt())
                .lastLoginAt(user.getLastLoginAt())
                .build();
    }

    private UserDTOs.AddressDTO mapToAddressDTO(Address address) {
        return UserDTOs.AddressDTO.builder()
                .id(address.getId())
                .userId(address.getUser().getId())
                .addressType(address.getAddressType().name())
                .fullName(address.getFullName())
                .phone(address.getPhone())
                .addressLine1(address.getAddressLine1())
                .addressLine2(address.getAddressLine2())
                .city(address.getCity())
                .state(address.getState())
                .postalCode(address.getPostalCode())
                .country(address.getCountry())
                .isDefault(address.getIsDefault())
                .createdAt(address.getCreatedAt())
                .build();
    }
}

// Made with Bob