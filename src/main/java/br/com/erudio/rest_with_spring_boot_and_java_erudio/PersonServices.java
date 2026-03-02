package br.com.erudio.rest_with_spring_boot_and_java_erudio;

import br.com.erudio.rest_with_spring_boot_and_java_erudio.model.Person;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

@Service
public class PersonServices {

    private final AtomicLong counter = new AtomicLong();
    private Logger logger = Logger.getLogger(PersonServices.class.getName());

    public Person findById(String id) {
        logger.info("Finding one Person!");

        Person person = new Person();
        person.setId(counter.incrementAndGet());
        person.setFirstName("Nicolas");
        person.setLastName("Santos");
        person.setAddress("Taubaté - São Paulo - Brasil");
        person.setGender("Male");

        return person;
    }
}
