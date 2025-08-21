package com.principiossolid.solid.shared.utilities;

import java.lang.reflect.Field;
import java.util.Map;

public final class PatcherUtil {
  public static void patch(Object object, Map<String, Object> fields) {
    for (Map.Entry<String, Object> entry : fields.entrySet()) {
      try {
        Field field = object.getClass().getDeclaredField(entry.getKey());
        if (!field.getType().isAssignableFrom(entry.getValue().getClass())) {
          throw new IllegalArgumentException("Field type mismatch for: " + entry.getKey());
        }
        field.setAccessible(true);
        field.set(object, entry.getValue());
      } catch (NoSuchFieldException | IllegalAccessException e) {
        throw new IllegalArgumentException("Invalid field: " + entry.getKey(), e);
      }
    }
  }
}
