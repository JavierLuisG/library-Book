package com.principiossolid.solid.shared.utilities;

import com.principiossolid.solid.application.exception.BadRequestException;

import java.util.UUID;

public final class ValidatorUtil {
  public static void idValidator(UUID id) {
    if (id == null) {
      throw new BadRequestException("Id required");
    }
  }

  public static void objectValidator(Object object) {
    if (object == null) {
      throw new BadRequestException("Required all data");
    }
  }
}
