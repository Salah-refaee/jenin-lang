package org.jenin.sr.ast;
import org.jenin.sr.values.*;
import org.jenin.sr.errors.*;
import org.jenin.sr.environment.*;

public class Variable implements ASTNode {
  private int slot;
  public Variable(int slot) {
    this.slot = slot;
  }
  public Value eval(Environment env) {
    // non-cache
    return env.get(slot);
  }
  public String toString(long indent) {
    return " ".repeat((int)indent) + "Variable(" + slot + ")";
  }
}