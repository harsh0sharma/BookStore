package com.bookstore.controller;

import com.bookstore.dto.ApiResponse;
import com.bookstore.dto.UserDTOs;
import com.bookstore.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "Users", description = "User profile and account management")
@SecurityRequirement(name = "bearerAuth")
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    @Operation(summary = "Get user profile", description = "Retrieve current user's profile information")
    public ResponseEntity<ApiResponse<UserDTOs.UserProfileDTO>> getUserProfile(
            @AuthenticationPrincipal UserDetails userDetails) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        UserDTOs.UserProfileDTO profile = userService.getUserProfile(userId);
        return ResponseEntity.ok(ApiResponse.<UserDTOs.UserProfileDTO>builder()
                .success(true)
                .data(profile)
                .build());
    }

    @PutMapping("/profile")
    @Operation(summary = "Update profile", description = "Update current user's profile information")
    public ResponseEntity<ApiResponse<UserDTOs.UserProfileDTO>> updateProfile(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody UserDTOs.UpdateProfileRequest request) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        UserDTOs.UserProfileDTO profile = userService.updateProfile(userId, request);
        return ResponseEntity.ok(ApiResponse.<UserDTOs.UserProfileDTO>builder()
                .success(true)
                .data(profile)
                .message("Profile updated successfully")
                .build());
    }

    @PostMapping("/change-password")
    @Operation(summary = "Change password", description = "Change current user's password")
    public ResponseEntity<ApiResponse<Void>> changePassword(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody UserDTOs.ChangePasswordRequest request) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        userService.changePassword(userId, request);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Password changed successfully")
                .build());
    }

    @GetMapping("/addresses")
    @Operation(summary = "Get addresses", description = "Retrieve all addresses for current user")
    public ResponseEntity<ApiResponse<UserDTOs.AddressesResponse>> getAddresses(
            @AuthenticationPrincipal UserDetails userDetails) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        UserDTOs.AddressesResponse addresses = userService.getAddresses(userId);
        return ResponseEntity.ok(ApiResponse.<UserDTOs.AddressesResponse>builder()
                .success(true)
                .data(addresses)
                .build());
    }

    @PostMapping("/addresses")
    @Operation(summary = "Add address", description = "Add a new address for current user")
    public ResponseEntity<ApiResponse<UserDTOs.AddressDTO>> addAddress(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody UserDTOs.AddressRequest request) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        UserDTOs.AddressDTO address = userService.addAddress(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<UserDTOs.AddressDTO>builder()
                        .success(true)
                        .data(address)
                        .message("Address added successfully")
                        .build());
    }

    @PutMapping("/addresses/{addressId}")
    @Operation(summary = "Update address", description = "Update an existing address")
    public ResponseEntity<ApiResponse<UserDTOs.AddressDTO>> updateAddress(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "Address ID") @PathVariable Long addressId,
            @Valid @RequestBody UserDTOs.AddressRequest request) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        UserDTOs.AddressDTO address = userService.updateAddress(userId, addressId, request);
        return ResponseEntity.ok(ApiResponse.<UserDTOs.AddressDTO>builder()
                .success(true)
                .data(address)
                .message("Address updated successfully")
                .build());
    }

    @DeleteMapping("/addresses/{addressId}")
    @Operation(summary = "Delete address", description = "Delete an address")
    public ResponseEntity<ApiResponse<Void>> deleteAddress(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "Address ID") @PathVariable Long addressId) {
        UUID userId = UUID.fromString(userDetails.getUsername());
        userService.deleteAddress(userId, addressId);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Address deleted successfully")
                .build());
    }
}

// Made with Bob