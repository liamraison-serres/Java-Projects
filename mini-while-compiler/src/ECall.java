import java.util.Vector;

import edu.polytechnique.xvm.asm.opcodes.GSB;
import edu.polytechnique.xvm.asm.opcodes.POP;
import edu.polytechnique.xvm.asm.opcodes.PRX;

public final class ECall extends AbstractExpr {
  public final String               name; // procedure name
  public final Vector<AbstractExpr> args; // arguments

  public ECall(String name, Vector<AbstractExpr> args) {
    this.name = name;
    this.args = args;
  }

  @Override
  public void codegen(CodeGen cg) {
	for (int i=0; i<args.size(); i++) {
	  AbstractExpr argument = args.get(i);
	  argument.codegen(cg);
	}
	String lbl = ProgramCodeGen.labelOfProcName(name);
	cg.pushInstruction(new GSB(lbl));
	for (int i=0; i<args.size(); i++) {
	  cg.pushInstruction(new POP());
	}
	cg.pushInstruction(new PRX());
  }
}
