
package org.jenin.sr;

import org.jenin.sr.errors.StackTraceTools;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.*;
import org.jenin.sr.ast.*;
import org.jenin.sr.values.*;
import org.jenin.sr.environment.*;


public class Main {
  public static final String VERSION = "0.0.1"; // pN = patch N

  public static void error(String message) {
   System.err.println("Error: " + message);
   StackTraceTools.dump();
  }

  public static void main(String[] args) {
    if (/*args.length == 1*/ true) {
      try {
        ASTNode program = new Program(
          new ASTNode[] {
            new Call("println", new ASTNode[] {
              new Literal(new JString("Hello, World!"))
            })
          },
          "<test>"
        );
        Environment env = new Environment(10);
        // sign native function println
        env.getFnTable().put("println", (FunctionInterface)new JavaFunction((Value[] vargs) -> {
          for (Value arg : vargs) {
            System.out.print(arg.toString());
          }
          System.out.println();
          return (Value)new JNull();
        }));
        program.eval(env);
      }
      /*catch (IOException e) {
        error("Failed to read file: " + e.getMessage());
      }*/ catch (Exception e) {
        error("Failed to parse file: " + e.getMessage());
      } 
    } else {
      System.out.println("Jenin Programming Language v" + VERSION);
      System.out.println("Usage: jenin <file>");
    }
  }
}