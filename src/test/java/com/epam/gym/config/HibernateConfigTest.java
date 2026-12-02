package com.epam.gym.config;

import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class HibernateConfigTest {

    @Test
    @EnabledIfSystemProperty(named = "run.db.tests", matches = "true")
    void shouldInitializeSpringAndHibernateContext() {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(HibernateConfig.class)) {
            assertNotNull(context.getBean(SessionFactory.class));
        }
    }
}
