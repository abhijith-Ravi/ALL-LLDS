package Repositories;

import Models.Doctor;
import enums.CATEGORY;

import java.util.*;

public class DoctorRepository {
    private Map<UUID, Doctor> DoctorMap = new HashMap<>();

    public void save(Doctor doctor){
        DoctorMap.put(doctor.getId(), doctor);
    }

    public Doctor findById(UUID id){return DoctorMap.get(id)}

    public List<Doctor> findBySpecialization(CATEGORY category){
        List<Doctor> result = new ArrayList<>();
        for(Doctor d : DoctorMap.values()){
            if(d.getCategory() == category){
                result.add(d);
            }
        }
        return result;
    }
}
