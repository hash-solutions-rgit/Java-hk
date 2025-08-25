package androidx.constraintlayout.solver.state;

import androidx.constraintlayout.solver.state.helpers.AlignHorizontallyReference;
import androidx.constraintlayout.solver.state.helpers.AlignVerticallyReference;
import androidx.constraintlayout.solver.state.helpers.BarrierReference;
import androidx.constraintlayout.solver.state.helpers.GuidelineReference;
import androidx.constraintlayout.solver.state.helpers.HorizontalChainReference;
import androidx.constraintlayout.solver.state.helpers.VerticalChainReference;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import java.util.HashMap;

public class State {
  static final int CONSTRAINT_RATIO = 2;
  
  static final int CONSTRAINT_SPREAD = 0;
  
  static final int CONSTRAINT_WRAP = 1;
  
  public static final Integer PARENT = Integer.valueOf(0);
  
  static final int UNKNOWN = -1;
  
  protected HashMap<Object, HelperReference> mHelperReferences = new HashMap<Object, HelperReference>();
  
  public final ConstraintReference mParent;
  
  protected HashMap<Object, Reference> mReferences = new HashMap<Object, Reference>();
  
  private int numHelpers;
  
  public State() {
    ConstraintReference constraintReference = new ConstraintReference(this);
    this.mParent = constraintReference;
    this.numHelpers = 0;
    this.mReferences.put(PARENT, constraintReference);
  }
  
  private String createHelperKey() {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("__HELPER_KEY_");
    int i = this.numHelpers;
    this.numHelpers = i + 1;
    stringBuilder.append(i);
    stringBuilder.append("__");
    return stringBuilder.toString();
  }
  
  public void apply(ConstraintWidgetContainer paramConstraintWidgetContainer) {
    paramConstraintWidgetContainer.removeAllChildren();
    this.mParent.getWidth().apply(this, (ConstraintWidget)paramConstraintWidgetContainer, 0);
    this.mParent.getHeight().apply(this, (ConstraintWidget)paramConstraintWidgetContainer, 1);
    for (Object object : this.mHelperReferences.keySet()) {
      HelperWidget helperWidget = ((HelperReference)this.mHelperReferences.get(object)).getHelperWidget();
      if (helperWidget != null) {
        Reference reference2 = this.mReferences.get(object);
        Reference reference1 = reference2;
        if (reference2 == null)
          reference1 = constraints(object); 
        reference1.setConstraintWidget((ConstraintWidget)helperWidget);
      } 
    } 
    for (Reference reference : this.mReferences.keySet()) {
      reference = this.mReferences.get(reference);
      if (reference != this.mParent) {
        ConstraintWidget constraintWidget = reference.getConstraintWidget();
        constraintWidget.setParent(null);
        if (reference instanceof GuidelineReference)
          reference.apply(); 
        paramConstraintWidgetContainer.add(constraintWidget);
        continue;
      } 
      reference.setConstraintWidget((ConstraintWidget)paramConstraintWidgetContainer);
    } 
    for (HelperReference helperReference : this.mHelperReferences.keySet()) {
      helperReference = this.mHelperReferences.get(helperReference);
      if (helperReference.getHelperWidget() != null) {
        for (Reference reference : helperReference.mReferences) {
          reference = this.mReferences.get(reference);
          helperReference.getHelperWidget().add(reference.getConstraintWidget());
        } 
        helperReference.apply();
      } 
    } 
    for (Object object : this.mReferences.keySet())
      ((Reference)this.mReferences.get(object)).apply(); 
  }
  
  public BarrierReference barrier(Object paramObject, Direction paramDirection) {
    paramObject = helper(paramObject, Helper.BARRIER);
    paramObject.setBarrierDirection(paramDirection);
    return (BarrierReference)paramObject;
  }
  
  public AlignHorizontallyReference centerHorizontally(Object... paramVarArgs) {
    AlignHorizontallyReference alignHorizontallyReference = (AlignHorizontallyReference)helper(null, Helper.ALIGN_HORIZONTALLY);
    alignHorizontallyReference.add(paramVarArgs);
    return alignHorizontallyReference;
  }
  
  public AlignVerticallyReference centerVertically(Object... paramVarArgs) {
    AlignVerticallyReference alignVerticallyReference = (AlignVerticallyReference)helper(null, Helper.ALIGN_VERTICALLY);
    alignVerticallyReference.add(paramVarArgs);
    return alignVerticallyReference;
  }
  
  public ConstraintReference constraints(Object paramObject) {
    Reference reference2 = this.mReferences.get(paramObject);
    Reference reference1 = reference2;
    if (reference2 == null) {
      reference1 = createConstraintReference(paramObject);
      this.mReferences.put(paramObject, reference1);
      reference1.setKey(paramObject);
    } 
    return (reference1 instanceof ConstraintReference) ? (ConstraintReference)reference1 : null;
  }
  
  public int convertDimension(Object paramObject) {
    return (paramObject instanceof Float) ? ((Float)paramObject).intValue() : ((paramObject instanceof Integer) ? ((Integer)paramObject).intValue() : 0);
  }
  
  public ConstraintReference createConstraintReference(Object paramObject) {
    return new ConstraintReference(this);
  }
  
  public void directMapping() {
    for (Object object : this.mReferences.keySet())
      constraints(object).setView(object); 
  }
  
  public GuidelineReference guideline(Object paramObject, int paramInt) {
    GuidelineReference guidelineReference;
    Reference reference2 = this.mReferences.get(paramObject);
    Reference reference1 = reference2;
    if (reference2 == null) {
      guidelineReference = new GuidelineReference(this);
      guidelineReference.setOrientation(paramInt);
      guidelineReference.setKey(paramObject);
      this.mReferences.put(paramObject, guidelineReference);
    } 
    return guidelineReference;
  }
  
  public State height(Dimension paramDimension) {
    return setHeight(paramDimension);
  }
  
  public HelperReference helper(Object paramObject, Helper paramHelper) {
    Object object = paramObject;
    if (paramObject == null)
      object = createHelperKey(); 
    HelperReference helperReference = this.mHelperReferences.get(object);
    paramObject = helperReference;
    if (helperReference == null) {
      int i = null.$SwitchMap$androidx$constraintlayout$solver$state$State$Helper[paramHelper.ordinal()];
      if (i != 1) {
        if (i != 2) {
          if (i != 3) {
            if (i != 4) {
              if (i != 5) {
                paramObject = new HelperReference(this, paramHelper);
              } else {
                paramObject = new BarrierReference(this);
              } 
            } else {
              paramObject = new AlignVerticallyReference(this);
            } 
          } else {
            paramObject = new AlignHorizontallyReference(this);
          } 
        } else {
          paramObject = new VerticalChainReference(this);
        } 
      } else {
        paramObject = new HorizontalChainReference(this);
      } 
      this.mHelperReferences.put(object, paramObject);
    } 
    return (HelperReference)paramObject;
  }
  
  public HorizontalChainReference horizontalChain(Object... paramVarArgs) {
    HorizontalChainReference horizontalChainReference = (HorizontalChainReference)helper(null, Helper.HORIZONTAL_CHAIN);
    horizontalChainReference.add(paramVarArgs);
    return horizontalChainReference;
  }
  
  public GuidelineReference horizontalGuideline(Object paramObject) {
    return guideline(paramObject, 0);
  }
  
  public void map(Object paramObject1, Object paramObject2) {
    constraints(paramObject1).setView(paramObject2);
  }
  
  Reference reference(Object paramObject) {
    return this.mReferences.get(paramObject);
  }
  
  public void reset() {
    this.mHelperReferences.clear();
  }
  
  public State setHeight(Dimension paramDimension) {
    this.mParent.setHeight(paramDimension);
    return this;
  }
  
  public State setWidth(Dimension paramDimension) {
    this.mParent.setWidth(paramDimension);
    return this;
  }
  
  public VerticalChainReference verticalChain(Object... paramVarArgs) {
    VerticalChainReference verticalChainReference = (VerticalChainReference)helper(null, Helper.VERTICAL_CHAIN);
    verticalChainReference.add(paramVarArgs);
    return verticalChainReference;
  }
  
  public GuidelineReference verticalGuideline(Object paramObject) {
    return guideline(paramObject, 1);
  }
  
  public State width(Dimension paramDimension) {
    return setWidth(paramDimension);
  }
  
  public enum Chain {
    PACKED, SPREAD, SPREAD_INSIDE;
    
    private static final Chain[] $VALUES;
    
    static {
      Chain chain1 = new Chain("SPREAD", 0);
      SPREAD = chain1;
      Chain chain2 = new Chain("SPREAD_INSIDE", 1);
      SPREAD_INSIDE = chain2;
      Chain chain3 = new Chain("PACKED", 2);
      PACKED = chain3;
      $VALUES = new Chain[] { chain1, chain2, chain3 };
    }
  }
  
  public enum Constraint {
    BASELINE_TO_BASELINE, BOTTOM_TO_BOTTOM, BOTTOM_TO_TOP, CENTER_HORIZONTALLY, CENTER_VERTICALLY, END_TO_END, END_TO_START, LEFT_TO_LEFT, LEFT_TO_RIGHT, RIGHT_TO_LEFT, RIGHT_TO_RIGHT, START_TO_END, START_TO_START, TOP_TO_BOTTOM, TOP_TO_TOP;
    
    private static final Constraint[] $VALUES;
    
    static {
      Constraint constraint8 = new Constraint("LEFT_TO_LEFT", 0);
      LEFT_TO_LEFT = constraint8;
      Constraint constraint14 = new Constraint("LEFT_TO_RIGHT", 1);
      LEFT_TO_RIGHT = constraint14;
      Constraint constraint3 = new Constraint("RIGHT_TO_LEFT", 2);
      RIGHT_TO_LEFT = constraint3;
      Constraint constraint11 = new Constraint("RIGHT_TO_RIGHT", 3);
      RIGHT_TO_RIGHT = constraint11;
      Constraint constraint7 = new Constraint("START_TO_START", 4);
      START_TO_START = constraint7;
      Constraint constraint2 = new Constraint("START_TO_END", 5);
      START_TO_END = constraint2;
      Constraint constraint15 = new Constraint("END_TO_START", 6);
      END_TO_START = constraint15;
      Constraint constraint5 = new Constraint("END_TO_END", 7);
      END_TO_END = constraint5;
      Constraint constraint12 = new Constraint("TOP_TO_TOP", 8);
      TOP_TO_TOP = constraint12;
      Constraint constraint10 = new Constraint("TOP_TO_BOTTOM", 9);
      TOP_TO_BOTTOM = constraint10;
      Constraint constraint13 = new Constraint("BOTTOM_TO_TOP", 10);
      BOTTOM_TO_TOP = constraint13;
      Constraint constraint6 = new Constraint("BOTTOM_TO_BOTTOM", 11);
      BOTTOM_TO_BOTTOM = constraint6;
      Constraint constraint9 = new Constraint("BASELINE_TO_BASELINE", 12);
      BASELINE_TO_BASELINE = constraint9;
      Constraint constraint4 = new Constraint("CENTER_HORIZONTALLY", 13);
      CENTER_HORIZONTALLY = constraint4;
      Constraint constraint1 = new Constraint("CENTER_VERTICALLY", 14);
      CENTER_VERTICALLY = constraint1;
      $VALUES = new Constraint[] { 
          constraint8, constraint14, constraint3, constraint11, constraint7, constraint2, constraint15, constraint5, constraint12, constraint10, 
          constraint13, constraint6, constraint9, constraint4, constraint1 };
    }
  }
  
  public enum Direction {
    BOTTOM, END, LEFT, RIGHT, START, TOP;
    
    private static final Direction[] $VALUES;
    
    static {
      Direction direction4 = new Direction("LEFT", 0);
      LEFT = direction4;
      Direction direction5 = new Direction("RIGHT", 1);
      RIGHT = direction5;
      Direction direction3 = new Direction("START", 2);
      START = direction3;
      Direction direction6 = new Direction("END", 3);
      END = direction6;
      Direction direction1 = new Direction("TOP", 4);
      TOP = direction1;
      Direction direction2 = new Direction("BOTTOM", 5);
      BOTTOM = direction2;
      $VALUES = new Direction[] { direction4, direction5, direction3, direction6, direction1, direction2 };
    }
  }
  
  public enum Helper {
    ALIGN_HORIZONTALLY, ALIGN_VERTICALLY, BARRIER, FLOW, HORIZONTAL_CHAIN, LAYER, VERTICAL_CHAIN;
    
    private static final Helper[] $VALUES;
    
    static {
      Helper helper2 = new Helper("HORIZONTAL_CHAIN", 0);
      HORIZONTAL_CHAIN = helper2;
      Helper helper5 = new Helper("VERTICAL_CHAIN", 1);
      VERTICAL_CHAIN = helper5;
      Helper helper1 = new Helper("ALIGN_HORIZONTALLY", 2);
      ALIGN_HORIZONTALLY = helper1;
      Helper helper6 = new Helper("ALIGN_VERTICALLY", 3);
      ALIGN_VERTICALLY = helper6;
      Helper helper7 = new Helper("BARRIER", 4);
      BARRIER = helper7;
      Helper helper3 = new Helper("LAYER", 5);
      LAYER = helper3;
      Helper helper4 = new Helper("FLOW", 6);
      FLOW = helper4;
      $VALUES = new Helper[] { helper2, helper5, helper1, helper6, helper7, helper3, helper4 };
    }
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\constraintlayout\solver\state\State.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */