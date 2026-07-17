package  org.jenin.sr.ast;
import org.jenin.sr.values.*;
import org.jenin.sr.environment.*;
import org.jenin.sr.*;

public class Literal implements ASTNode {
  private Value value;
  public Literal(Value value) {
    this.value = value;
  }
  public Value eval(Environment env) {
    return value;
  }
  public String toString(long indent) {
    StringBuilder sb = new StringBuilder();
    sb.append(" ".repeat((int)indent));
    sb.append("Literal(" + value.toString() + ")\n");
    return sb.toString();
  }
}