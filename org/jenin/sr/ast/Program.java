package org.jenin.sr.ast;
import org.jenin.sr.values.*;
import org.jenin.sr.environment.*;
import java.util.*;
import org.jenin.sr.*;
import org.jenin.sr.errors.*;
import org.jenin.sr.additional.*;

public class Program implements ASTNode {
  private String name;
  private ASTNode[] statements;
  public Program(ASTNode[] statements, String name) {
    this.statements = statements;
    this.name = name;
  }
  public Value eval(Environment env) {
    int depth = StackTraceTools.depth();
    StackTraceTools.add("<debug>", new Pair<>(0, 0), name);
    Value result = null;
    for (ASTNode statement : statements) {
      result = statement.eval(env);
    }
    return result;
  }
  public String toString(long indent) {
    StringBuilder sb = new StringBuilder();
    sb.append(name + " {\n");
    for (ASTNode statement : statements) {
      sb.append(statement.toString(indent + 2));
    }
    sb.append("}\n");
    return sb.toString();
  }
}