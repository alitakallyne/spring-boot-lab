package br.com.Alita.rest_with_spring_boot_and_java.mapper.custom;

import br.com.Alita.rest_with_spring_boot_and_java.data.dto.v2.PersonDtoV2;
import br.com.Alita.rest_with_spring_boot_and_java.model.Person;
import org.springframework.stereotype.Service;

import java.io.Serial;
import java.util.Date;

@Service
public class PersonMapper {
    public PersonDtoV2 convertEntityToDTO(Person person) {
        PersonDtoV2 dto = new PersonDtoV2();
        dto.setId(person.getId());
        dto.setFirstName(person.getFirstName());
        dto.setLastName(person.getLastName());
        dto.setBirthDay(new Date());
        dto.setAddress(person.getAddress());
        dto.setGender(person.getGender());
        return dto;
    }

    public Person convertDTOtoEntity(PersonDtoV2 person) {
        Person entity = new Person();
        entity.setId(person.getId());
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        // entity.setBirthDay(new Date());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());
        return entity;
    }
}
