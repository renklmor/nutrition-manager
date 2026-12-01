package ch.zhaw.it.pm3.nutritionmanager.dto;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;

import ch.zhaw.it.pm3.nutritionmanager.model.Profile;

/**
 * Mapper that converts between Profile and ProfileDto.
 */
public final class ProfileMapper {

    private ProfileMapper() {
        // utility class
    }

    /**
     * Creates a new Profile instance from a ProfileDto.
     * This ensures consistent field mapping in one place.
     *
     * @param dto the ProfileDto
     * @return a newly created Profile instance
     */
    public static Profile fromDto(ProfileDto dto) throws IllegalArgumentException {
        Objects.requireNonNull(dto, "dto must not be null");
        Profile profile = new Profile();
        updateProfileFromDto(profile, dto);
        return profile;
    }

    /**
     * Updates an existing Profile entity with non-null values from a ProfileDto.
     * This method performs a partial update, only modifying fields that are present
     * (non-null) in the provided DTO.
     *
     * @param profile the Profile entity to be updated, must not be null
     * @param dto the ProfileDto containing the updated values, must not be null
     * @throws NullPointerException if either profile or dto is null
     * @throws IllegalArgumentException if any validation constraints are violated during the update
     */
    public static void updateProfileFromDto(Profile profile, ProfileDto dto) throws IllegalArgumentException {
        Objects.requireNonNull(profile, "profile must not be null");
        Objects.requireNonNull(dto, "dto must not be null");

        Optional.ofNullable(dto.getOpenRouterKey()).ifPresent(profile::setOpenRouterKey);
        Optional.ofNullable(dto.getName()).ifPresent(profile::setName);
        Optional.ofNullable(dto.getAge()).ifPresent(profile::setAge);
        Optional.ofNullable(dto.getWeight()).ifPresent(profile::setWeight);
        Optional.ofNullable(dto.getHeight()).ifPresent(profile::setHeight);
        Optional.ofNullable(dto.getGender()).ifPresent(profile::setGender);
        Optional.ofNullable(dto.getActivity()).ifPresent(profile::setActivity);
        Optional.ofNullable(dto.getSelectedConstituents()).ifPresent(selected -> 
            profile.setSelectedConstituents(new HashSet<>(selected))
        );
    }
}
