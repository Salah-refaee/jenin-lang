package org.jenin.sr.values;

public interface Value {
  public String toString();
  public Value type();
  public Value copy();
  public Value isequal(Value v);
}