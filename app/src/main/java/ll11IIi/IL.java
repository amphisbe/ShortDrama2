package ll11IIi;

import li1.IIi;
import org.python.core.PySystemState;

/* JADX INFO: renamed from: ll11IIi.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final /* synthetic */ int f31463IL1Iii = 0;

    static {
        try {
            int iM13042iILilI = IIi.m13042iILilI(PySystemState.class.getField("version").get(null).toString());
            ClassLoader classLoader = I1I.class.getClassLoader();
            try {
                if (iM13042iILilI >= 2005000) {
                    androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(classLoader.loadClass("freemarker.ext.jython._Jython25VersionAdapter").newInstance());
                } else if (iM13042iILilI >= 2002000) {
                    androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(classLoader.loadClass("freemarker.ext.jython._Jython22VersionAdapter").newInstance());
                } else {
                    androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(classLoader.loadClass("freemarker.ext.jython._Jython20And21VersionAdapter").newInstance());
                }
            } catch (ClassNotFoundException e) {
                throw IL1Iii(e);
            } catch (IllegalAccessException e2) {
                throw IL1Iii(e2);
            } catch (InstantiationException e3) {
                throw IL1Iii(e3);
            }
        } catch (Exception e4) {
            throw new RuntimeException("Failed to get Jython version: " + e4);
        }
    }

    public static RuntimeException IL1Iii(Exception exc) {
        return new RuntimeException("Unexpected exception when creating JythonVersionAdapter", exc);
    }
}
