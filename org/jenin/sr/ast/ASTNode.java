package  org.jenin.sr.ast;
import org.jenin.sr.values.*;
import org.jenin.sr.environment.*;

public interface ASTNode {
  public Value eval(Environment env);
  public String toString(long indent);
}