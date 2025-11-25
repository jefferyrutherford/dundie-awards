package com.ninjaone.dundie_awards.model;

import com.ninjaone.dundie_awards.model.id.NominationID;
import jakarta.persistence.*;

import java.time.Instant;


@Entity
@Table(name = "nomination")
public class Nomination {


    @EmbeddedId
    private NominationID id;

    // --- Employee Relationships ---

    // Maps the 'voterId' from NominationId to the foreign key column 'voter_id'
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("voterId")
    @JoinColumn(name = "voter_id", nullable = false)
    private Employee voter; // <--- Linked to your Employee entity

    // Maps the 'nomineeId' from NominationId to the foreign key column 'nominee_id'
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("nomineeId")
    @JoinColumn(name = "nominee_id", nullable = false)
    private Employee nominee; // <--- Linked to your Employee entity

    // --- Other Relationships ---

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("awardId") // <--- This name MUST match the field name in NominationId
    @JoinColumn(name = "award_id", nullable = false)
    private Award award;
    // --- Other Fields ---

    private String reason;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    // Getters and Setters (Use Lombok's @Data or manual methods)
}
