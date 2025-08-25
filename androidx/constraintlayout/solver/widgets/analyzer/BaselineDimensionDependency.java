package androidx.constraintlayout.solver.widgets.analyzer;

class BaselineDimensionDependency extends DimensionDependency {
  public BaselineDimensionDependency(WidgetRun paramWidgetRun) {
    super(paramWidgetRun);
  }
  
  public void update(DependencyNode paramDependencyNode) {
    ((VerticalWidgetRun)this.run).baseline.margin = this.run.widget.getBaselineDistance();
    this.resolved = true;
  }
}


/* Location:              D:\Downloads\dex-tools-v2.4\dex-tools-v2.4\base-dex2jar.jar!\androidx\constraintlayout\solver\widgets\analyzer\BaselineDimensionDependency.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */