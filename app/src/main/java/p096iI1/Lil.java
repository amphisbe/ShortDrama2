package p096iI1;

import java.util.Map;
import org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences;
import org.greenrobot.osgi.service.prefs.BackingStoreException;
import org.greenrobot.osgi.service.prefs.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Lil extends IiL {
    public Lil() {
        super(null, "");
    }

    @Override // p096iI1.IiL, org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences, org.greenrobot.osgi.service.prefs.IL1Iii
    public IL1Iii IL1Iii(String str) {
        return m10210I(str, true);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public synchronized IEclipsePreferences m10211LlLiLL(String str, Object obj) {
        Map map = this.f30043I1I;
        if (map == null) {
            return null;
        }
        Object obj2 = map.get(str);
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof IEclipsePreferences) {
            return (IEclipsePreferences) obj2;
        }
        IEclipsePreferences iEclipsePreferencesM10220IiL = lIiI.m10218il().m10220IiL(str);
        m10187ILl(str, iEclipsePreferencesM10220IiL);
        return iEclipsePreferencesM10220IiL;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public IL1Iii m10210I(String str, boolean z) {
        int i;
        int length;
        IEclipsePreferences iEclipsePreferencesM102091;
        String strSubstring;
        if (str.length() != 0 && (str.length() != 1 || str.charAt(0) != '/')) {
            if (str.charAt(0) == '/') {
                i = 1;
            } else {
                i = 0;
            }
            int iIndexOf = str.indexOf(47, i + 1);
            if (iIndexOf == -1) {
                length = str.length();
            } else {
                length = iIndexOf;
            }
            String strSubstring2 = str.substring(i, length);
            if (z) {
                iEclipsePreferencesM102091 = m10211LlLiLL(strSubstring2, null);
                if (iEclipsePreferencesM102091 == null) {
                    iEclipsePreferencesM102091 = new IiL(this, strSubstring2);
                    m10187ILl(strSubstring2, iEclipsePreferencesM102091);
                }
            } else {
                iEclipsePreferencesM102091 = m102091(strSubstring2, null, false);
                if (iEclipsePreferencesM102091 == null) {
                    return null;
                }
            }
            if (iIndexOf == -1) {
                strSubstring = "";
            } else {
                strSubstring = str.substring(iIndexOf + 1);
            }
            return iEclipsePreferencesM102091.IL1Iii(strSubstring);
        }
        return this;
    }

    @Override // p096iI1.IiL, org.greenrobot.osgi.service.prefs.IL1Iii
    public void flush() throws BackingStoreException {
        BackingStoreException backingStoreException = null;
        for (String str : mo10189IL()) {
            try {
                IL1Iii(str).flush();
            } catch (BackingStoreException e) {
                if (backingStoreException == null) {
                    backingStoreException = e;
                }
            }
        }
        if (backingStoreException != null) {
            throw backingStoreException;
        }
    }
}
