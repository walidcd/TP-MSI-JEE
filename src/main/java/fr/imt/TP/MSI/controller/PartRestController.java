package fr.imt.TP.MSI.controller;
import fr.imt.TP.MSI.Entities.PartEntity;
import fr.imt.TP.MSI.dto.PartDto;
import fr.imt.TP.MSI.mapper.PartMapper;
import fr.imt.TP.MSI.service.PartService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping(value = "/service/part", produces = MediaType.APPLICATION_JSON_VALUE)
public class PartRestController {


    private final PartService service;


    public PartRestController(PartService service) {
        this.service = service;
    }


    @GetMapping
    public List<PartDto> getAll() {
        return service.findAll().stream().map(PartMapper::entityToDto).toList();
    }


    @GetMapping("/page")
    public Page<PartDto> getPage(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return service.findAll(pageable).map(PartMapper::entityToDto);
    }


    @GetMapping("/search/{q}")
    public List<PartDto> search(@PathVariable String q) {
        return service.search(q).stream().map(PartMapper::entityToDto).toList();
    }


    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PartDto> create(@RequestBody PartDto dto) {
        PartEntity saved = service.save(PartMapper.dtoToEntity(dto));
        return new ResponseEntity<>(PartMapper.entityToDto(saved), HttpStatus.CREATED);
    }


    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public PartDto update(@RequestBody PartDto dto) {
        PartEntity updated = service.save(PartMapper.dtoToEntity(dto));
        return PartMapper.entityToDto(updated);
    }


    @DeleteMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> delete(@RequestBody PartDto dto) {
        service.delete(PartMapper.dtoToEntity(dto));
        return ResponseEntity.noContent().build();
    }
}