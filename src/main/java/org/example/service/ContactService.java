package org.example.service;

import org.example.dto.ContactDto;
import org.example.entity.Contact;
import org.example.repository.ContactRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {
private final ContactRepository repository;
public ContactService(ContactRepository repository){
    this.repository=repository;
}
//public Contact save(Contact contact){
//  return   repository.save(contact);
//}
    public Contact saveFromDto(ContactDto dto){
Contact contact=new Contact();
        contact.setName(dto.getName());
        contact.setEmail(dto.getEmail());
        contact.setPhone(dto.getPhone());
        contact.setGroupName(dto.getGroupName());
return repository.save(contact);
    }
    public Contact updateFromDto(Long id,ContactDto dto){
Contact present=repository.findById(id).orElseThrow();
        present.setName(dto.getName());
        present.setEmail(dto.getEmail());
        present.setPhone(dto.getPhone());
        present.setGroupName(dto.getGroupName());
        return repository.save(present);
    }
public Contact getById(Long id){
    return repository.findById(id).orElseThrow();
}
public List<Contact>getAll(){
    return repository.findAll();
}
    public void delete(Long id) {
        repository.deleteById(id);
    }
//public Contact update(Long id,Contact contact){
//    Contact present=repository.findById(id).orElseThrow();
//    present.setEmail(contact.getEmail());
//    present.setName(contact.getName());
//    present.setPhone(contact.getPhone());
//    present.setGroupName(contact.getGroupName());
//    return repository.save(present);
//}
public List<Contact> getByGroup(String group){
    return repository.findByGroupName(group);
}


public Page<Contact> getAllPaginated(int page,int size){
return repository.findAll(PageRequest.of(page,size));
}

}