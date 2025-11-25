package com.ninjaone.dundie_awards.model.id;

import jakarta.persistence.Embeddable;
import lombok.Data;


import java.io.Serializable;
import java.util.Objects;

@Embeddable
@Data
public class NominationID implements Serializable {

    private long voterId;
    private long nomineeId;
    private long awardId;
    private int award_year;

    public NominationID() {}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NominationID that = (NominationID) o;
        return award_year == that.award_year &&
                Objects.equals(voterId, that.voterId) &&
                Objects.equals(nomineeId, that.nomineeId) &&
                Objects.equals(awardId, that.awardId);

    }

    @Override
    public int hashCode() {
        return Objects.hash(voterId, nomineeId, awardId, award_year);
    }
}
