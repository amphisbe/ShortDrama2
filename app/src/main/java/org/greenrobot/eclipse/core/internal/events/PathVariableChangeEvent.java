package org.greenrobot.eclipse.core.internal.events;

import iI1Lll.iILLL1;
import java.util.EventObject;
import p165lil.InterfaceC1101;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class PathVariableChangeEvent extends EventObject {
    private static final long serialVersionUID = 1;
    private int type;
    private InterfaceC1101 value;
    private String variableName;

    public int getType() {
        return this.type;
    }

    public InterfaceC1101 getValue() {
        return this.value;
    }

    public String getVariableName() {
        return this.variableName;
    }

    @Override // java.util.EventObject
    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getName());
        sb.append("[variable = ");
        sb.append(this.variableName);
        sb.append(", type = ");
        sb.append(new String[]{"VARIABLE_CHANGED", "VARIABLE_CREATED", "VARIABLE_DELETED"}[this.type - 1]);
        if (this.type != 3) {
            sb.append(", value = ");
            sb.append(this.value);
        }
        sb.append("]");
        return sb.toString();
    }

    public PathVariableChangeEvent(iILLL1 iilll1, String str, InterfaceC1101 interfaceC1101, int i) {
        super(iilll1);
        if (i >= 1 && i <= 3) {
            this.variableName = str;
            this.value = interfaceC1101;
            this.type = i;
        } else {
            throw new IllegalArgumentException("Invalid event type: " + i);
        }
    }
}
