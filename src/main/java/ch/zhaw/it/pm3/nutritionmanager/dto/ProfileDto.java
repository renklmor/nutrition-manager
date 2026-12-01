package ch.zhaw.it.pm3.nutritionmanager.dto;

import java.util.HashSet;
import java.util.Set;

import ch.zhaw.it.pm3.nutritionmanager.model.Activity;
import ch.zhaw.it.pm3.nutritionmanager.model.Constituent;
import ch.zhaw.it.pm3.nutritionmanager.model.Gender;
import lombok.Getter;
import lombok.Setter;

/**
 * Data Transfer Object for user profile information.
 */
@Getter
@Setter
public class ProfileDto {

    private String openRouterKey;
    private String name;
    private Integer age;
    private Integer weight;
    private Integer height;
    private Gender gender;
    private Activity activity;
    private Set<Constituent> selectedConstituents = new HashSet<>();

    /**
     * default Constructor.
     */
    public ProfileDto() {
        // default constructor
    }

    /**
     * Sets the selected constituents with a defensive copy.
     *
     * @param selectedConstituents the set of selected constituents
     */
    public void setSelectedConstituents(Set<Constituent> selectedConstituents) {
        if (selectedConstituents == null) {
            this.selectedConstituents = new HashSet<>();
        } else {
            this.selectedConstituents = new HashSet<>(selectedConstituents);
        }
    }
}
