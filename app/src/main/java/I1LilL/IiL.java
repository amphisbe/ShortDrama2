package I1LilL;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: I1LilL.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Object f21109IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final I1I f21110ILil;

    /* JADX INFO: renamed from: I1LilL.I丨iL$I1I */
    public interface I1I {
        List<String> IL1Iii(Object obj);
    }

    /* JADX INFO: renamed from: I1LilL.I丨iL$ILil */
    public static class ILil implements I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Class f21111IL1Iii;

        public final Bundle ILil(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) this.f21111IL1Iii), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Objects.toString(this.f21111IL1Iii);
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        public ILil(Class cls) {
            this.f21111IL1Iii = cls;
        }

        @Override // I1LilL.IiL.I1I
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public List IL1Iii(Context context) {
            Bundle bundleILil = ILil(context);
            if (bundleILil == null) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : bundleILil.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundleILil.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ComponentRegistrar m150IL(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new InvalidRegistrarException(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (ClassNotFoundException unused) {
            String.format("Class %s is not an found.", str);
            return null;
        } catch (IllegalAccessException e) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e);
        } catch (InstantiationException e2) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e2);
        } catch (NoSuchMethodException e3) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e3);
        } catch (InvocationTargetException e4) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e4);
        }
    }

    public static IiL I1I(Context context, Class cls) {
        return new IiL(context, new ILil(cls));
    }

    public List ILil() {
        ArrayList arrayList = new ArrayList();
        for (final String str : this.f21110ILil.IL1Iii(this.f21109IL1Iii)) {
            arrayList.add(new Ilii.I1I() { // from class: I1LilL.iI丨LLL1
                @Override // Ilii.I1I
                public final Object get() {
                    return IiL.m150IL(str);
                }
            });
        }
        return arrayList;
    }

    public IiL(Object obj, I1I i1i) {
        this.f21109IL1Iii = obj;
        this.f21110ILil = i1i;
    }
}
