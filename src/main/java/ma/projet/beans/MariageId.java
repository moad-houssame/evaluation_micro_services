package ma.projet.beans;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;
import javax.persistence.Embeddable;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Embeddable
public class MariageId implements Serializable {
    private int hommeId;
    private int femmeId;

    // We need dateDebut as part of the key if a man can marry the same woman
    // multiple times (e.g. remarry after divorce).
    // The requirement says "failed marriages" so yes, divorce implies ends.
    // However, keeping it simple as per standard composite key usually involving
    // FKs only, unless date is part of PK.
    // Let's assume (homme, femme, dateDebut) is unique or just (homme, femme) is
    // unique at a time?
    // If they divorce and remarry, (homme, femme) is not unique.
    // The previous exercise implies just fields. I will add dateDebut to ID just in
    // case? No, usually not recommended for dates in keys.
    // I'll stick to simple hommeId + femmeId but adding an extra field for
    // uniqueness might be needed if they remarry.
    // Given the exercise level, maybe they don't remarry the SAME woman.

    public MariageId() {
    }

    public MariageId(int hommeId, int femmeId) {
        this.hommeId = hommeId;
        this.femmeId = femmeId;
    }

    public int getHommeId() {
        return hommeId;
    }

    public void setHommeId(int hommeId) {
        this.hommeId = hommeId;
    }

    public int getFemmeId() {
        return femmeId;
    }

    public void setFemmeId(int femmeId) {
        this.femmeId = femmeId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(femmeId, hommeId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        MariageId other = (MariageId) obj;
        return femmeId == other.femmeId && hommeId == other.hommeId;
    }
}
