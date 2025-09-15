package fr.imt.TP.MSI.service;

import fr.imt.TP.MSI.Entities.JobOffer;
import fr.imt.TP.MSI.Entities.Student;
import fr.imt.TP.MSI.dto.JobOfferDto;
import fr.imt.TP.MSI.mapper.JobOfferMapper;
import fr.imt.TP.MSI.repository.JobOfferRepository;
import fr.imt.TP.MSI.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class JobOfferServiceImpl implements JobOfferService {


    private final JobOfferRepository jobOfferRepository;
    private final StudentRepository studentRepository;


    @Override
    public JobOfferDto findOneJobOffer(UUID jobOfferId) {
        return jobOfferRepository.findById(jobOfferId)
                .map(JobOfferMapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException("JobOffer not found: " + jobOfferId));
    }


    @Override
    public List<JobOfferDto> findAllJobOffers(int page, int size) {
        return jobOfferRepository.findAll(PageRequest.of(page, size))
                .map(JobOfferMapper::toDto)
                .getContent();
    }


    @Override
    public JobOfferDto createJobOffer(JobOfferDto dto) {
        Student student = studentRepository.findById(dto.getStudentEmail())
                .orElseThrow(() -> new EntityNotFoundException("Student not found: " + dto.getStudentEmail()));
        JobOffer entity = JobOffer.builder()
                .title(dto.getTitle())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .startDayTime(dto.getStartDayTime())
                .endDayTime(dto.getEndDayTime())
                .student(student)
                .creationDatetime(dto.getCreationDatetime() != null ? dto.getCreationDatetime() : Instant.now())
                .creationTimestamp(dto.getCreationTimestamp() != null ? dto.getCreationTimestamp() : Instant.now())
                .expirationDays(dto.getExpirationDays())
                .build();
        return JobOfferMapper.toDto(jobOfferRepository.save(entity));
    }


    @Override
    public JobOfferDto updateJobOffer(JobOfferDto dto) {
        if (dto.getUid() == null) {
            throw new IllegalArgumentException("JobOffer uid is required for update");
        }
        JobOffer entity = jobOfferRepository.findById(dto.getUid())
                .orElseThrow(() -> new EntityNotFoundException("JobOffer not found: " + dto.getUid()));


        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getStartDate() != null) entity.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null) entity.setEndDate(dto.getEndDate());
        if (dto.getStartDayTime() != null) entity.setStartDayTime(dto.getStartDayTime());
        if (dto.getEndDayTime() != null) entity.setEndDayTime(dto.getEndDayTime());
        if (dto.getStudentEmail() != null) {
            Student s = studentRepository.findById(dto.getStudentEmail())
                    .orElseThrow(() -> new EntityNotFoundException("Student not found: " + dto.getStudentEmail()));
            entity.setStudent(s);
        }
        if (dto.getCreationDatetime() != null) entity.setCreationDatetime(dto.getCreationDatetime());
        if (dto.getCreationTimestamp() != null) entity.setCreationTimestamp(dto.getCreationTimestamp());
        if (dto.getExpirationDays() >= 0) entity.setExpirationDays(dto.getExpirationDays());


        return JobOfferMapper.toDto(jobOfferRepository.save(entity));
    }


    @Override
    public void cancelJobOffer(UUID jobOfferId) {
        if (!jobOfferRepository.existsById(jobOfferId)) {
            throw new EntityNotFoundException("JobOffer not found: " + jobOfferId);
        }
        jobOfferRepository.deleteById(jobOfferId);
    }
}
