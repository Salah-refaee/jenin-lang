package org.jenin.sr.values;
import org.jenin.sr.values.*;
import java.util.*;

public class JInteger implements Value {
  private int value;
  public JInteger(int value) {
    this.value = value;
  }
  public String toString() {
    return Integer.toString(value);
  }
  public Value type() {
    return new JString("Integer");
  }
  public Value copy() {
    return new JInteger(value);
  }
  public Value isequal(Value v) {
    if (!(v instanceof JInteger)) {
      return new JBoolean(false);
    }
    return new JBoolean(value == Integer.parseInt(v.toString()));
  }
}