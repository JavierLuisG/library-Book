package com.principiossolid.solid.shared.utilities;

import com.principiossolid.solid.application.exception.BadRequestException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ValidatorUtilTest {
  @Test
  void idValidatorResultThrow() {
    UUID id = null;
    assertThrows(BadRequestException.class, () -> ValidatorUtil.idValidator(id));
  }

  @Test
  void objectValidatorResultThrow() {
    Object object = null;
    assertThrows(BadRequestException.class, () -> ValidatorUtil.objectValidator(object));
  }
}