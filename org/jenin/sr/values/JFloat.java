package org.jenin.sr.values;
import org.jenin.sr.values.*;
import java.util.*;

public class JFloat implements Value {
  private float value;
  public JFloat(float value) {
    this.value = value;
  }
  public String toString() {
    return Float.toString(value);
  }
  public Value type() {
    return new JString("Float");
  }
  public Value copy() {
    return new JFloat(value);
  }
  public Value isequal(Value v) {
    if (!(v instanceof JFloat)) {
      return new JBoolean(false);
    }
    return new JBoolean(value == Float.parseFloat(v.toString()));
  }
}