package p002I1L11L;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: I1L丨11L.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f21147IL1Iii;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m180IL(Class cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }

    public final ApplicationInfo IL1Iii() {
        return this.f21147IL1Iii.getPackageManager().getApplicationInfo(this.f21147IL1Iii.getPackageName(), 128);
    }

    public List ILil() {
        Log.isLoggable("ManifestParser", 3);
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfoIL1Iii = IL1Iii();
            if (applicationInfoIL1Iii != null && applicationInfoIL1Iii.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Objects.toString(applicationInfoIL1Iii.metaData);
                }
                for (String str : applicationInfoIL1Iii.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfoIL1Iii.metaData.get(str))) {
                        I1I(str);
                        arrayList.add(null);
                        Log.isLoggable("ManifestParser", 3);
                    }
                }
                Log.isLoggable("ManifestParser", 3);
                return arrayList;
            }
            Log.isLoggable("ManifestParser", 3);
            return arrayList;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.isLoggable("ManifestParser", 6);
            return arrayList;
        }
    }

    public IL(Context context) {
        this.f21147IL1Iii = context;
    }

    public static ILil I1I(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Object objNewInstance = null;
            try {
                objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            } catch (IllegalAccessException e) {
                m180IL(cls, e);
            } catch (InstantiationException e2) {
                m180IL(cls, e2);
            } catch (NoSuchMethodException e3) {
                m180IL(cls, e3);
            } catch (InvocationTargetException e4) {
                m180IL(cls, e4);
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + objNewInstance);
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }
}
