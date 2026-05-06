package com.google.appinventor.components.runtime;

import android.graphics.Paint;
import android.view.View;
import com.androidplot.xy.BoundaryMode;
import com.androidplot.xy.LineAndPointFormatter;
import com.androidplot.xy.LineAndPointRenderer;
import com.androidplot.xy.SimpleXYSeries;
import com.androidplot.xy.XYPlot;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.YailList;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.VISUALIZATION, description = "XYChart component allows you blah blah blah blah blah", version = 1)
@UsesLibraries(libraries = "Androidplot-core-0.5.0-release.jar")
@SimpleObject
public final class XYChart extends AndroidViewComponent {
    private static final int HISTORY_SIZE = 30;
    private String legendX;
    private String legendY;
    private String legendZ;
    private String title;
    private SimpleXYSeries xAxisSeries;
    private LinkedList<Number> xHistory;
    private String xLabel;
    private float xMaxValue;
    private float xMinValue;
    private XYPlot xyPlot;
    private SimpleXYSeries yAxisSeries;
    private LinkedList<Number> yHistory;
    private String yLabel;
    private float yMaxValue;
    private float yMinValue;
    private SimpleXYSeries zAxisSeries;
    private LinkedList<Number> zHistory;

    public XYChart(ComponentContainer container) {
        super(container);
        this.title = "Title";
        this.legendX = " X Axis";
        this.legendY = " Y Axis";
        this.legendZ = " Z Axis";
        this.xMinValue = 0.0f;
        this.xMaxValue = 30.0f;
        this.xLabel = "X Axis";
        this.yMinValue = -180.0f;
        this.yMaxValue = 359.0f;
        this.yLabel = "Y Axis";
        this.xyPlot = new XYPlot(container.$context(), this.title);
        this.xHistory = new LinkedList<>();
        this.yHistory = new LinkedList<>();
        this.zHistory = new LinkedList<>();
        this.xyPlot.setBorderPaint((Paint) null);
        this.xyPlot.setMinimumWidth(-2);
        this.xyPlot.setMinimumHeight(222);
        this.xAxisSeries = new SimpleXYSeries(this.legendX);
        this.yAxisSeries = new SimpleXYSeries(this.legendY);
        this.zAxisSeries = new SimpleXYSeries(this.legendZ);
        this.xyPlot.disableAllMarkup();
        this.xyPlot.addSeries(this.xAxisSeries, LineAndPointRenderer.class, new LineAndPointFormatter(-65536, -65536, (Integer) null));
        this.xyPlot.addSeries(this.yAxisSeries, LineAndPointRenderer.class, new LineAndPointFormatter(Integer.valueOf(Component.COLOR_GREEN), Integer.valueOf(Component.COLOR_GREEN), (Integer) null));
        this.xyPlot.addSeries(this.zAxisSeries, LineAndPointRenderer.class, new LineAndPointFormatter(Integer.valueOf(Component.COLOR_BLUE), Integer.valueOf(Component.COLOR_BLUE), (Integer) null));
        container.$add(this);
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "0", editorType = PropertyTypeConstants.PROPERTY_TYPE_FLOAT)
    public void XMinValue(float value) {
        this.xMinValue = value;
        this.xyPlot.setDomainBoundaries(Float.valueOf(value), Float.valueOf(this.xMaxValue), BoundaryMode.FIXED);
        this.xyPlot.redraw();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float XMinValue() {
        return this.xMinValue;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "Title", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void Title(String title) {
        this.title = title;
        this.xyPlot.setTitle(title);
        this.xyPlot.redraw();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String Title() {
        return this.title;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "30", editorType = PropertyTypeConstants.PROPERTY_TYPE_FLOAT)
    public void XMaxValue(float value) {
        this.xMaxValue = value;
        this.xyPlot.setDomainBoundaries(Float.valueOf(this.xMinValue), Float.valueOf(value), BoundaryMode.FIXED);
        this.xyPlot.redraw();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float XMaxValue() {
        return this.xMaxValue;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "X Axis", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void XAxisLabel(String value) {
        this.xLabel = value;
        this.xyPlot.setDomainLabel(value);
        this.xyPlot.redraw();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String XAxisLabel() {
        return this.xLabel;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "-180", editorType = PropertyTypeConstants.PROPERTY_TYPE_FLOAT)
    public void YMinValue(float value) {
        this.yMinValue = value;
        this.xyPlot.setRangeBoundaries(Float.valueOf(value), Float.valueOf(this.yMaxValue), BoundaryMode.FIXED);
        this.xyPlot.redraw();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float YMinValue() {
        return this.yMinValue;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "359", editorType = PropertyTypeConstants.PROPERTY_TYPE_FLOAT)
    public void YMaxValue(float value) {
        this.yMaxValue = value;
        this.xyPlot.setRangeBoundaries(Float.valueOf(this.yMinValue), Float.valueOf(value), BoundaryMode.FIXED);
        this.xyPlot.redraw();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float YMaxValue() {
        return this.yMaxValue;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "Y Axis", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void YAxisLabel(String value) {
        this.yLabel = value;
        this.xyPlot.setRangeLabel(value);
        this.xyPlot.redraw();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String YAxisLabel() {
        return this.yLabel;
    }

    @SimpleProperty
    public void RefreshChart(YailList valuesList) {
        if (valuesList != null && valuesList.size() != 0) {
            Object[] objects = valuesList.toStringArray();
            int dataSize = valuesList.size();
            Float x = new Float(objects[0] + "");
            Float y = dataSize > 1 ? new Float(objects[1] + "") : null;
            Float z = dataSize > 2 ? new Float(objects[2] + "") : null;
            if (this.xHistory.size() > 30) {
                this.xHistory.removeFirst();
                if (dataSize > 1) {
                    this.yHistory.removeFirst();
                }
                if (dataSize > 2) {
                    this.zHistory.removeFirst();
                }
            }
            this.xHistory.addLast(x);
            if (dataSize > 1) {
                this.yHistory.addLast(y);
            }
            if (dataSize > 2) {
                this.zHistory.addLast(z);
            }
            this.xAxisSeries.setModel(this.xHistory, SimpleXYSeries.ArrayFormat.Y_VALS_ONLY);
            if (dataSize > 1) {
                this.yAxisSeries.setModel(this.yHistory, SimpleXYSeries.ArrayFormat.Y_VALS_ONLY);
            }
            if (dataSize > 2) {
                this.zAxisSeries.setModel(this.zHistory, SimpleXYSeries.ArrayFormat.Y_VALS_ONLY);
            }
            this.xyPlot.redraw();
        }
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.xyPlot;
    }
}
