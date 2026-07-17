package org.jenin.sr.ast;
import org.jenin.sr.values.*;
import org.jenin.sr.environment.*;
import org.jenin.sr.*;
import org.jenin.sr.values.*;

public class Define implements ASTNode {
  private int slot;
  private String name;
  private ASTNode value; // ASTNode because it could be an expression or something else
  
  public Define(int slot, ASTNode value) {
    this.slot = slot;
    this.name = name;
    this.value = value;
  }
  public Value eval(Environment env) {
    Value v = value.eval(env);
    env.set(slot, name, v);
    return null;
  }
  public String toString(long indent) {
    StringBuilder sb = new StringBuilder();
    sb.append(" ".repeat((int)indent));
    sb.append("Define(" + slot + ", " + name + ", " + value.toString(indent + 2) + ")\n");
    return sb.toString();
  }
}