package org.jenin.sr.values;
import org.jenin.sr.values.*;
import java.util.*;
import org.jenin.sr.*;
import java.util.function.Function; 

/*
Thu 16 Jul 2026: patch
* replace Value with FunctionInterface
* replace List<Value> with Value[]
*/
public class JavaFunction implements FunctionInterface {
  private Function<Value[], Value> function;
  public JavaFunction(Function<Value[], Value> function) {
    this.function = function;
  }
  public Value call(Value[] args) {
    return function.apply(args);
  }
  public Object getValue() {
    return function;
  }
  public String toString() {
    return "JavaFunction";
  }
  public Value copy() {
    return new JavaFunction(function);
  }
  public Value type() {
    return new JString("JavaFunction");
  }
  public Value isequal(Value other) {
    return new JBoolean(other instanceof JavaFunction && ((JavaFunction)other).function == function);
  }
}