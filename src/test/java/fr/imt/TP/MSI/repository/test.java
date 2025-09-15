package fr.imt.TP.MSI.repository;

import fr.imt.TP.MSI.Entities.JobOffer;
import fr.imt.TP.MSI.Entities.Speciality;
import fr.imt.TP.MSI.Entities.Student;
import fr.imt.TP.MSI.enums.SpecialityCategory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

@DataJpaTest
class JobOfferRepositoryTest {


    @Autowired
    private SpecialityRepository specialityRepository;
    @Autowired private StudentRepository studentRepository;
    @Autowired private JobOfferRepository jobOfferRepository;


    private JobOffer buildAndPersistGraph() {
// Speciality
        Speciality sp = Speciality.builder()
                .name("Software Engineering")
                .category(SpecialityCategory.DEVELOPMENT)
                .build();
        sp = specialityRepository.save(sp);


// Student
        Student st = Student.builder()
                .firstname("Ada")
                .lastname("Lovelace")
                .studentNumber("S0001")
                .speciality(sp)
                .lastLoginTimestamp(Instant.now())
                .build();
        st = studentRepository.save(st);


// JobOffer
        JobOffer offer = JobOffer.builder()
                .title("Intern Java Developer")
                .startDate(LocalDate.now())
                .endDate(LocalDate.now().plusMonths(6))
                .startDayTime(LocalTime.of(9, 0))
                .endDayTime(LocalTime.of(17, 0))
                .student(st)
                .creationDatetime(Instant.now())
                .creationTimestamp(Instant.now())
                .expirationDays(30)
                .build();
        return jobOfferRepository.save(offer);
    }


    @Test
    void insertEntity() {
        JobOffer original = buildAndPersistGraph();
        Assertions.assertNotNull(original.getUid(), "UID should be generated");
    }


    @Test
    void selectEntity() {
        JobOffer original = buildAndPersistGraph();
        Optional<JobOffer> found = jobOfferRepository.findById(original.getUid());
        Assertions.assertTrue(found.isPresent());
        Assertions.assertEquals(original, found.get(), "Found JobOffer is not the same as the original");
    }


    @Test
    void updateEntity() {
        JobOffer original = buildAndPersistGraph();
        original.setTitle("Updated title");
        original.setExpirationDays(45);
        JobOffer updated = jobOfferRepository.save(original);
        Assertions.assertEquals(original, updated);
        Assertions.assertEquals(45, updated.getExpirationDays());
    }


    @Test
    void deleteEntity() {
        JobOffer original = buildAndPersistGraph();
        jobOfferRepository.deleteById(original.getUid());
        Assertions.assertTrue(jobOfferRepository.findById(original.getUid()).isEmpty(),
                "The deleted JobOffer still found");
    }
}
