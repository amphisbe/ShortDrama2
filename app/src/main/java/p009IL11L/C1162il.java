package p009IL11L;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: IL11L丨.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C1162il implements IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f21264I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f21265IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IiL f21266ILil;

    /* JADX INFO: renamed from: IL11L丨.丨il$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f21267IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Map f21268ILil = null;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static Bundle m277IL(Context context) {
            ServiceInfo serviceInfo;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128)) == null) {
                    return null;
                }
                return serviceInfo.metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        public I1I ILil(String str) {
            String str2 = (String) I1I().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (I1I) Class.forName(str2).asSubclass(I1I.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException unused) {
                String.format("Class %s is not found.", str2);
                return null;
            } catch (IllegalAccessException unused2) {
                String.format("Could not instantiate %s.", str2);
                return null;
            } catch (InstantiationException unused3) {
                String.format("Could not instantiate %s.", str2);
                return null;
            } catch (NoSuchMethodException unused4) {
                String.format("Could not instantiate %s", str2);
                return null;
            } catch (InvocationTargetException unused5) {
                String.format("Could not instantiate %s", str2);
                return null;
            }
        }

        public final Map I1I() {
            if (this.f21268ILil == null) {
                this.f21268ILil = IL1Iii(this.f21267IL1Iii);
            }
            return this.f21268ILil;
        }

        public IL1Iii(Context context) {
            this.f21267IL1Iii = context;
        }

        public final Map IL1Iii(Context context) {
            Bundle bundleM277IL = m277IL(context);
            if (bundleM277IL == null) {
                return Collections.EMPTY_MAP;
            }
            HashMap map = new HashMap();
            for (String str : bundleM277IL.keySet()) {
                Object obj = bundleM277IL.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }
    }

    public C1162il(Context context, IiL iiL) {
        this(new IL1Iii(context), iiL);
    }

    @Override // p009IL11L.IL
    public synchronized Ll1 get(String str) {
        if (this.f21264I1I.containsKey(str)) {
            return (Ll1) this.f21264I1I.get(str);
        }
        I1I i1iILil = this.f21265IL1Iii.ILil(str);
        if (i1iILil == null) {
            return null;
        }
        Ll1 ll1Create = i1iILil.create(this.f21266ILil.IL1Iii(str));
        this.f21264I1I.put(str, ll1Create);
        return ll1Create;
    }

    public C1162il(IL1Iii iL1Iii, IiL iiL) {
        this.f21264I1I = new HashMap();
        this.f21265IL1Iii = iL1Iii;
        this.f21266ILil = iiL;
    }
}
