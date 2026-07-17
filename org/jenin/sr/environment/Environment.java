package org.jenin.sr.environment;
import org.jenin.sr.values.*;
import org.jenin.sr.additional.*;
import java.util.*;

public final class Environment {
  private final Value[] slots;
  private final String[] debugNames;
  private final HashMap<String, FunctionInterface> fntable = new HashMap<>();

  public Environment(int size) {
    slots = new Value[size];
    debugNames = new String[size];
  }

  public Value get(int slot) {
    return slots[slot];
  }

  public void set(int slot, String name, Value value) {
    slots[slot] = value;
    debugNames[slot] = name;
  }

  public String getDebugName(int slot) {
    return debugNames[slot];
  }

  public HashMap<String, FunctionInterface> getFnTable() {
    return fntable;
  }

  public void setFnTableElement(String name, FunctionInterface fn) {
    fntable.put(name, fn);
  }

  public FunctionInterface getFnTableElement(String name) {
    return fntable.get(name);
  }
}