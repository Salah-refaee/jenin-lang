package  org.jenin.sr.values;
import org.jenin.sr.environment.*;
import org.jenin.sr.ast.*;
import java.util.*;

public class JNull implements Value {
  public static final JNull NULL = new JNull(); // singleton
  public JNull() {}
  public String toString() { return "null"; }
  public Value copy() { return this; }
  public Value type() { return new JString("Null"); }
  public Value isequal(Value v) {
    return new JBoolean(v == this);
  }
}