package org.greenrobot.osgi.framework;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* JADX INFO: renamed from: org.greenrobot.osgi.framework.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final List f32841IL1Iii;

    /* JADX INFO: renamed from: org.greenrobot.osgi.framework.L丨1丨1丨I$IL1Iii */
    public class IL1Iii implements PrivilegedAction {
        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public ServiceLoader run() {
            return ServiceLoader.load(p012ILl.IL1Iii.class, p012ILl.IL1Iii.class.getClassLoader());
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.osgi.framework.L丨1丨1丨I$ILil */
    public class ILil implements PrivilegedAction {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Class f32842IL1Iii;

        public ILil(Class cls) {
            this.f32842IL1Iii = cls;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return this.f32842IL1Iii.getClassLoader();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = ((ServiceLoader) AccessController.doPrivileged(new IL1Iii())).iterator();
            while (it.hasNext()) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
                arrayList.add(null);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        f32841IL1Iii = Collections.unmodifiableList(arrayList);
    }

    public static I1I ILil(Class cls) {
        AccessController.doPrivileged(new ILil(cls));
        Iterator it = f32841IL1Iii.iterator();
        if (!it.hasNext()) {
            return null;
        }
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
        throw null;
    }

    public static IiL IL1Iii(String str) {
        return p277LLl.IL1Iii.I1I(str);
    }
}
