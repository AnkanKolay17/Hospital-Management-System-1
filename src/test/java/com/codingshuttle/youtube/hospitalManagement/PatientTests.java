package com.codingshuttle.youtube.hospitalManagement;

import com.codingshuttle.youtube.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.codingshuttle.youtube.hospitalManagement.entity.Patient;
import com.codingshuttle.youtube.hospitalManagement.entity.type.BloodGroupType;
import com.codingshuttle.youtube.hospitalManagement.repository.PatientRepository;
import com.codingshuttle.youtube.hospitalManagement.service.PatientService;
//import org.hibernate.query.Page;
import org.springframework.data.domain.Page;

//import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
//import org.springframework.data.domain.Sort;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepositories(){
//        List<Patient> patientList=patientRepository.findAll();
        List<Patient> patientList=patientRepository.findAllPatientWithAppointment();
        System.out.println(patientList);

//        Patient p1=new Patient();
//        patientRepository.save(p1);
    }

    @Test
    public void testTransactionMethod(){
//        Patient patient=patientService.getPatientById(1L);
//        Patient patient = patientRepository.findByName("Divya Patel");

//        List<Patient> patientList=patientRepository.findByBirthDateOrEmail(LocalDate.of(1995,8,20),"diya.patel@example.com");

//        List<Patient> patientList=patientRepository.findByNameContaining("Di");
//        List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroupType.valueOf("A_POSITIVE"));

//        List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(1988,3,14));
//        for(Patient patient:patientList){
//            System.out.println(patient);
//        }

//        List<Object[]> bloodGroupList=patientRepository.countEachBloodGroupType();
//        for(Object[] objects: bloodGroupList){
//            System.out.println(objects[0]+" "+objects[1]);
//        }

        Page<Patient> patientList = patientRepository.findAllPatients(PageRequest.of(1, 2, Sort.by("name")));

        for(Patient patient: patientList) {
            System.out.println(patient);
        }




        List<BloodGroupCountResponseEntity> bloodGroupList=patientRepository.countEachBloodGroupType();
        for(BloodGroupCountResponseEntity bloodGroupCountResponseEntity: bloodGroupList){
            System.out.println(bloodGroupCountResponseEntity);
        }



//        System.out.println(patient);

    }
}
