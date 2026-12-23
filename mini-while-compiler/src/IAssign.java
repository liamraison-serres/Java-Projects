import edu.polytechnique.xvm.asm.opcodes.*;
import java.util.Optional;
import edu.polytechnique.mjava.ast.LValue;

@SuppressWarnings("unused")
public final class IAssign extends AbstractInstruction {
  
  public final Optional<LValue<AbstractExpr>> lvalue; // (optional) left-value
  public AbstractExpr rvalue; // right-value (expression)

  public IAssign(Optional<String> lvalue, AbstractExpr rvalue) {
	this.lvalue = lvalue.map((x) -> new LValue<AbstractExpr>(x));
	this.rvalue = rvalue;
  }

  public IAssign(LValue<AbstractExpr> lvalue, AbstractExpr rvalue) {
	this.lvalue = Optional.of(lvalue);
	this.rvalue = rvalue;
  }

  @Override
  public void codegen(CodeGen cg) {
	  if (lvalue.isPresent()) {
	    int offset = cg.localVariableOffset(lvalue.get().name);
	    rvalue.codegen(cg);
	    cg.pushInstruction(new WFR(offset));
	  }
	  else {
		rvalue.codegen(cg);
		cg.pushInstruction(new POP());
	  }
  }
}
