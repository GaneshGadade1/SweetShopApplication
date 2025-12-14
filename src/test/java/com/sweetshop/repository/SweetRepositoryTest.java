package com.sweetshop.repository;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import com.sweetshop.model.Sweet;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
public class SweetRepositoryTest 
{
    @Autowired
    private ISweetRepository sweetRepository;
    
    @Test
    void shouldSaveSweet() 
    {
        Sweet sweet = new Sweet(null, "ladoo", "indian", 10.0, 50);
        Sweet saved = sweetRepository.save(sweet);

        assertNotNull(saved.getId());
    }
}
