package p096iI1;

import org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences;
import p074L1lI.iILLL1;
import p165lil.InterfaceC1101;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IL1Iii implements iILLL1 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iILLL1)) {
            return false;
        }
        iILLL1 iilll1 = (iILLL1) obj;
        if (!getName().equals(iilll1.getName())) {
            return false;
        }
        InterfaceC1101 location = getLocation();
        InterfaceC1101 location2 = iilll1.getLocation();
        return location == null ? location2 == null : location.equals(location2);
    }

    @Override // p074L1lI.iILLL1
    public abstract InterfaceC1101 getLocation();

    @Override // p074L1lI.iILLL1
    public abstract String getName();

    @Override // p074L1lI.iILLL1
    public IEclipsePreferences IL1Iii(String str) {
        if (str != null) {
            return (IEclipsePreferences) lIiI.m10218il().IL1Iii().IL1Iii(getName()).IL1Iii(str);
        }
        throw new IllegalArgumentException();
    }

    public int hashCode() {
        return getName().hashCode();
    }
}
