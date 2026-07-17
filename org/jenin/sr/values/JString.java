package org.jenin.sr.values;
import org.jenin.sr.values.*;
import java.util.*;

public class JString implements Value {
  private String value;
  public JString(String value) {
    this.value = value;
  }
  public String toString() {
    return value;
  }
  public Value type() {
    return new JString("String");
  }
  public Value copy() {
    return new JString(value);
  }
  public Value isequal(Value v) {
    if (!(v instanceof JString)) {
      return new JBoolean(false);
    }
    return new JBoolean(value.equals(v.toString()));
  }
}