package freemarker.debug;

import i1l.IL1Iii;
import java.util.EventObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class EnvironmentSuspendedEvent extends EventObject {
    private static final long serialVersionUID = 1;
    private final IL1Iii env;
    private final int line;
    private final String name;

    public IL1Iii getEnvironment() {
        return this.env;
    }

    public int getLine() {
        return this.line;
    }

    public String getName() {
        return this.name;
    }

    public EnvironmentSuspendedEvent(Object obj, String str, int i, IL1Iii iL1Iii) {
        super(obj);
        this.name = str;
        this.line = i;
        this.env = iL1Iii;
    }
}
