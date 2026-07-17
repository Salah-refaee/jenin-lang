package org.jenin.sr.ast;
import org.jenin.sr.values.*;
import org.jenin.sr.environment.*;
import java.util.*;

public class Call implements ASTNode {
  private String name;  // unused for now
  private ASTNode[] args;
  public Call(String name, ASTNode[] args) {
    this.name = name;
    this.args = args;
  }
  public Value eval(Environment env) {
    Value[] values = new Value[args.length];
    for (int i = 0; i < args.length; i++) {
      values[i] = args[i].eval(env);
    }
    return env.getFnTableElement(name).call(values);
  }
  public String toString(long indent) {
    return " ".repeat((int)indent) + "Call(" + name + ", " + args + ")";
  }
}