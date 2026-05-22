package com.scorestream.official.entity;

import com.scorestream.official.constant.db.DbLength;
import com.scorestream.official.constant.schema.OfficialSchema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(
        name = OfficialSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = OfficialSchema.UK_EXTERNAL_REF_ID,
                        columnNames = OfficialSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = OfficialSchema.IDX_NAME,
                        columnList = OfficialSchema.COL_NAME
                ),
                @Index(
                        name = OfficialSchema.IDX_COUNTRY,
                        columnList = OfficialSchema.COL_COUNTRY
                ),
                @Index(
                        name = OfficialSchema.IDX_ACTIVE,
                        columnList = OfficialSchema.COL_IS_ACTIVE
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class Official extends BaseEntity {

    @Column(
            name = OfficialSchema.COL_NAME,
            nullable = false,
            length = DbLength.NAME
    )
    private String name;

    @Column(
            name = OfficialSchema.COL_COUNTRY,
            length = DbLength.COUNTRY
    )
    private String country;

    @Column(
            name = OfficialSchema.COL_COUNTRY_CODE,
            length = DbLength.COUNTRY_CODE
    )
    private String countryCode;

    @Column(
            name = OfficialSchema.COL_PROFILE_IMAGE_URL,
            length = DbLength.URL
    )
    private String profileImageUrl;

    @Column(
            name = OfficialSchema.COL_IS_ACTIVE,
            nullable = false
    )
    private boolean active;

    @Column(
            name = OfficialSchema.COL_EXTERNAL_REF_ID,
            nullable = false,
            unique = true,
            updatable = false
    )
    private UUID externalRefId;

    @PrePersist
    private void prePersistOfficial() {
        if (this.externalRefId == null) {
            this.externalRefId = UUID.randomUUID();
        }

        validateOfficial();
        this.active = true;
    }

    @PreUpdate
    private void preUpdateOfficial() {
        validateOfficial();
    }

    public void updateBasicInformation(
            String name,
            String country,
            String countryCode
    ) {
        this.name = name;
        this.country = country;
        this.countryCode = normalizeCountryCode(countryCode);
    }

    public void updateProfileImage(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    private void validateOfficial() {
        if (this.name == null || this.name.isBlank()) {
            throw new IllegalStateException("Official name is required");
        }

        this.name = this.name.trim();

        if (this.country != null) {
            this.country = this.country.trim();
        }

        this.countryCode = normalizeCountryCode(this.countryCode);

        if (this.profileImageUrl != null) {
            this.profileImageUrl = this.profileImageUrl.trim();
        }
    }

    private String normalizeCountryCode(String countryCode) {
        if (countryCode == null || countryCode.isBlank()) {
            return null;
        }

        return countryCode.trim().toUpperCase();
    }
}