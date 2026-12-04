package za.co.mafeka.divorceelguia.dto.office;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Builder
public record OfficeRequest(
        String name,
        String type,
        String description,

        @JsonProperty("what-they-do")
        String whatTheyDo,

        @JsonProperty("what-they-dont-do")
        String whatTheyDontDo,

        @JsonProperty("contact-number")
        String contactNumber,
        String whatsapp,

        @JsonProperty("email-address")
        String emailAddress,

        String website,

        @JsonProperty("address-line1")
        String addressLine1,

        String city,
        String province,
        Double gpsLat,
        Double gpsLng,

        @JsonProperty("operating-hours")
        String operatingHours,

        @JsonProperty("language_spoken")
        String languagesSpoken, // comma separated: English,Sesotho

        @JsonProperty("capacity-notes")
        String capacityNotes, // e.g. Waiting 2-4 weeks

        @JsonProperty("is-active")
        Boolean isActive,

        @JsonProperty("verified-at")
        LocalDateTime verifiedAt,

        @JsonProperty("services")
        Set<UUID> legalServices
) {}