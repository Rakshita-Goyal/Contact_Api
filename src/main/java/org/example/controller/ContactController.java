package org.example.controller;

import org.example.dto.ContactDto;
import org.example.entity.Contact;
import org.example.service.ContactService;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {
    private final ContactService service;

    public ContactController(ContactService service) {
        this.service = service;
    }

    @PostMapping
    public Contact create(@Valid @RequestBody ContactDto contact) {
        return service.saveFromDto(contact);
    }

    @GetMapping
    public List<Contact> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Contact getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/group/{groupName}")
    public List<Contact> getByGroup(@PathVariable String groupName) {
        return service.getByGroup(groupName);
    }

    @GetMapping("/paginated")
    public Page<Contact> getAllPaginated(@RequestParam(defaultValue = "0") int page,
                                         @RequestParam(defaultValue = "10") int size){
        return  service.getAllPaginated(page,size);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
    @PutMapping("/{id}")
    public Contact update(@PathVariable Long id,
                          @Valid @RequestBody ContactDto contact) {
        return service.updateFromDto(id, contact);
    }


}
