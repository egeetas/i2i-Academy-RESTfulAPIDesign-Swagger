package com.i2i.academy.swagger;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SwaggerApplicationTests {

    @Test
    void applicationEntryPointExists() {
        assertThat(SwaggerApplication.class).isNotNull();
    }
}
