package fr.imt.TP.MSI.service;

import fr.imt.TP.MSI.Entities.PartEntity;
import fr.imt.TP.MSI.repository.PartRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class PartService {


    private final PartRepository repository;


    public PartService(PartRepository repository) {
        this.repository = repository;
    }


    public PartEntity save(PartEntity entity) { return repository.save(entity); }


    public void delete(PartEntity entity) {
        if (entity.getId() != null) repository.deleteById(entity.getId());
        else if (entity.getName() != null) {
            PartEntity found = repository.findFirstByName(entity.getName());
            if (found != null) repository.delete(found);
        }
    }


    public PartEntity findFirstByName(String name) { return repository.findFirstByName(name); }


    public List<PartEntity> findAll() { return repository.findAll(); }


    public Page<PartEntity> findAll(Pageable page) { return repository.findAll(page); }


    public List<PartEntity> search(String q) {
        return repository.findByNameContainingIgnoreCaseOrSupplierCodeContainingIgnoreCase(q, q);
    }
}