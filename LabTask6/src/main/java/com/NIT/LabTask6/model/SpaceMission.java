package com.NIT.LabTask6.model;

import com.NIT.LabTask6.validation.CollectionValidator;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

public class SpaceMission {

    private List<String> crewMembers;
    private ArrayList<String> equipment;
    private Vector<String> missionStages;
    private Set<String> researchAreas;
    private LinkedHashSet<String> emergencyProtocols;
    private Map<String, String> crewRoles;

    public List<String> getCrewMembers() {
        return crewMembers;
    }

    public void setCrewMembers(List<String> crewMembers) {
        this.crewMembers = CollectionValidator.requireNonEmptyList(crewMembers, "crewMembers");
    }

    public ArrayList<String> getEquipment() {
        return equipment;
    }

    public void setEquipment(ArrayList<String> equipment) {
        this.equipment = new ArrayList<>(CollectionValidator.requireNonEmptyList(equipment, "equipment"));
    }

    public Vector<String> getMissionStages() {
        return missionStages;
    }

    public void setMissionStages(Vector<String> missionStages) {
        this.missionStages = CollectionValidator.requireNonEmptyVector(missionStages, "missionStages");
    }

    public Set<String> getResearchAreas() {
        return researchAreas;
    }

    public void setResearchAreas(Set<String> researchAreas) {
        this.researchAreas = CollectionValidator.requireNonEmptySet(researchAreas, "researchAreas");
    }

    public LinkedHashSet<String> getEmergencyProtocols() {
        return emergencyProtocols;
    }

    public void setEmergencyProtocols(LinkedHashSet<String> emergencyProtocols) {
        this.emergencyProtocols = new LinkedHashSet<>(
                CollectionValidator.requireNonEmptySet(emergencyProtocols, "emergencyProtocols"));
    }

    public Map<String, String> getCrewRoles() {
        return crewRoles;
    }

    public void setCrewRoles(Map<String, String> crewRoles) {
        this.crewRoles = CollectionValidator.requireNonEmptyMap(crewRoles, "crewRoles");
    }

    @Override
    public String toString() {
        return "SpaceMission [crewMembers=" + crewMembers + ", equipment=" + equipment
                + ", missionStages=" + missionStages + ", researchAreas=" + researchAreas
                + ", emergencyProtocols=" + emergencyProtocols + ", crewRoles=" + crewRoles + "]";
    }
}
