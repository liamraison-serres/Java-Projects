import java.util.*;

import edu.polytechnique.xvm.asm.*;
import edu.polytechnique.xvm.asm.interfaces.*;

public final class CodeGen {
  private Vector<AsmInstruction> instructions;
  private Map<String, Integer>   labels;
  private Map<String, Integer>   offsets;

  public CodeGen() {
    this.instructions = new Vector<AsmInstruction>();
    this.labels = new HashMap<String, Integer>();
    this.offsets = new HashMap<String, Integer>();
  }

  @SuppressWarnings("unused")
  private static int labelc = 0;

  public static String generateLabel() {
	labelc+=1;
	return ("l"+Integer.toString(labelc));
	// Generate a fresh label using `labelc'.
    // For example, lXXX where XXX is the value of labelc.
    // Two generated labels should never be equal.
    // A label must start with a lowercase letter.
  }

  public void pushLabel(String label) {
	int l = instructions.size();
	labels.put(label,l);
  }

  public void pushInstruction(AsmInstruction asm) {
    instructions.add(asm);
  }

  public void pushLocalVariable(String name, int offset) {
    offsets.put(name,offset);
  }
  
  public void clearLocals() {
    this.offsets.clear();
  }
  
  public int localVariableOffset (String name) {
	return (offsets.get(name));
  }
  
  @Override
  public String toString() {
    return Printer.programToString(this.instructions, this.labels);
  }
}
