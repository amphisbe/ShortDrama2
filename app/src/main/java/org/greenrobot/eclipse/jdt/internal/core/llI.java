package org.greenrobot.eclipse.jdt.internal.core;

import iiiL.llI11I;
import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.internal.core.ClasspathEntry;
import org.greenrobot.osgi.service.prefs.BackingStoreException;
import p165lil.LlIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class llI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Map f32748IL1Iii;

    public final void IL1Iii() {
        String str;
        this.f32748IL1Iii = new HashMap();
        IEclipsePreferences iEclipsePreferencesM15034LIll = JavaModelManager.m15021().m15034LIll();
        try {
            boolean z = false;
            for (String str2 : iEclipsePreferencesM15034LIll.keys()) {
                if (str2.startsWith("org.greenrobot.eclipse.jdt.core.userLibrary.") && (str = iEclipsePreferencesM15034LIll.get(str2, null)) != null) {
                    String strSubstring = str2.substring(44);
                    try {
                        this.f32748IL1Iii.put(strSubstring, llI11I.IL1Iii(new StringReader(str)));
                    } catch (IOException | ClasspathEntry.AssertionFailedException e) {
                        p172ll1lLI.LlLI1.m13657(e, "Exception while initializing user library " + strSubstring);
                        iEclipsePreferencesM15034LIll.remove(str2);
                        z = true;
                    }
                }
            }
            if (z) {
                try {
                    iEclipsePreferencesM15034LIll.flush();
                } catch (BackingStoreException e2) {
                    p172ll1lLI.LlLI1.m13657(e2, "Exception while flusing instance preferences");
                }
            }
        } catch (BackingStoreException e3) {
            p172ll1lLI.LlLI1.m13657(e3, "Exception while initializing user libraries");
        }
    }

    public void ILil(String str, String str2) {
        try {
            new LlIl("org.greenrobot.eclipse.jdt.USER_LIBRARY").mo13224iILLL1(str);
            iI1Lll.Lil.I1I();
            throw null;
        } catch (IOException e) {
            e = e;
            p172ll1lLI.LlLI1.m13657(e, "Exception while decoding user library '" + str + "'.");
        } catch (JavaModelException e2) {
            p172ll1lLI.LlLI1.m13657(e2, "Exception while setting user library '" + str + "'.");
        } catch (ClasspathEntry.AssertionFailedException e3) {
            e = e3;
            p172ll1lLI.LlLI1.m13657(e, "Exception while decoding user library '" + str + "'.");
        }
    }

    public llI() {
        IL1Iii();
    }
}
