package br.com.Alita.rest_with_spring_boot_and_java.controller;

import br.com.Alita.rest_with_spring_boot_and_java.controller.docs.PersonControllerDocs;
import br.com.Alita.rest_with_spring_boot_and_java.data.dto.PersonDto;
import br.com.Alita.rest_with_spring_boot_and_java.service.PersonServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/person/v1")
public class PersonController implements PersonControllerDocs {

    @Autowired
    private PersonServices service;

      @GetMapping(produces = {
              MediaType.APPLICATION_JSON_VALUE,
              MediaType.APPLICATION_XML_VALUE,
              MediaType.APPLICATION_YAML_VALUE})
    public List<PersonDto> findAll() {
        return service.findAll();
    }


    @GetMapping(value = "/{id}",
            produces = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE,
                    MediaType.APPLICATION_YAML_VALUE}
    )
    public PersonDto findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }
    @PostMapping(
            consumes = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE,
                    MediaType.APPLICATION_YAML_VALUE},
            produces = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE,
                    MediaType.APPLICATION_YAML_VALUE}
    )
    public PersonDto create(@RequestBody PersonDto person) {
        return service.create(person);
    }

    @PutMapping(
            consumes = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE,
                    MediaType.APPLICATION_YAML_VALUE},
            produces = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE,
                    MediaType.APPLICATION_YAML_VALUE}
    )
    public PersonDto update(@RequestBody PersonDto person) {
        return service.update(person);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {

          service.delete(id);
          return  ResponseEntity.noContent().build();
    }
}
