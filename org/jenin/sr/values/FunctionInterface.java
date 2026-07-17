package org.jenin.sr.values;

public interface FunctionInterface extends Value {
  public Value call(Value[] args);
  public Value type();
  public Value copy();
  public Value isequal(Value v);
  public String toString();
}