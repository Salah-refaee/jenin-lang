package org.jenin.sr.values;
import org.jenin.sr.values.*;
import java.util.*;

public  class JBoolean implements Value {
  private boolean value;
  public JBoolean(boolean value) {
    this.value = value;
  }
  public String toString() {
    return Boolean.toString(value);
  }
  public Value type() {
    return new JString("Boolean");
  }
  public Value copy() {
    return new JBoolean(value);
  }
  public Value isequal(Value v) {
    if (!(v instanceof JBoolean)) {
      return new JBoolean(false);
    }
    return new JBoolean(value == Boolean.parseBoolean(v.toString()));
  }
}