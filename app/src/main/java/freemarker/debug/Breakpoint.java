package freemarker.debug;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Breakpoint implements Serializable, Comparable {
    private static final long serialVersionUID = 1;
    private final int line;
    private final String templateName;

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Breakpoint breakpoint = (Breakpoint) obj;
        int iCompareTo = this.templateName.compareTo(breakpoint.templateName);
        return iCompareTo == 0 ? this.line - breakpoint.line : iCompareTo;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Breakpoint) {
            Breakpoint breakpoint = (Breakpoint) obj;
            if (breakpoint.templateName.equals(this.templateName) && breakpoint.line == this.line) {
                return true;
            }
        }
        return false;
    }

    public int getLine() {
        return this.line;
    }

    public String getLocationString() {
        return this.templateName + ":" + this.line;
    }

    public String getTemplateName() {
        return this.templateName;
    }

    public int hashCode() {
        return this.templateName.hashCode() + (this.line * 31);
    }

    public Breakpoint(String str, int i) {
        this.templateName = str;
        this.line = i;
    }
}
