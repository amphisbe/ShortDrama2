package com.tapjoy;

import android.content.Context;
import android.content.pm.ActivityInfo;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/tapjoy/TJIntegrationCheck;", "", "", "integrationCheck", "()V", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTJIntegrationCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TJIntegrationCheck.kt\ncom/tapjoy/TJIntegrationCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,211:1\n1549#2:212\n1620#2,3:213\n*S KotlinDebug\n*F\n+ 1 TJIntegrationCheck.kt\ncom/tapjoy/TJIntegrationCheck\n*L\n78#1:212\n78#1:213,3\n*E\n"})
public final class TJIntegrationCheck {

    @NotNull
    public static final TJIntegrationCheck INSTANCE = new TJIntegrationCheck();
    public static final String[] a = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"};
    public static final List b = CollectionsKt.listOf((Object[]) new String[]{"com.tapjoy.TJAdUnitActivity", "com.tapjoy.TJWebViewActivity"});

    public static void a(List list) throws TapjoyIntegrationException {
        int i = 0;
        String str = "";
        for (String str2 : b) {
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ActivityInfo) it.next()).name);
            }
            if (!arrayList.contains(str2)) {
                str = str + (i > 0 ? ", " : "") + str2;
                i++;
            }
        }
        if (str.length() > 0) {
            throw new TapjoyIntegrationException("Missing " + str + " " + (i == 1 ? "activity" : "activities") + " in AndroidManifest.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003a A[Catch: NameNotFoundException -> 0x00c4, TryCatch #0 {NameNotFoundException -> 0x00c4, blocks: (B:4:0x000d, B:6:0x0013, B:9:0x001f, B:11:0x0023, B:13:0x0027, B:17:0x002d, B:19:0x0030, B:21:0x003e, B:22:0x0045, B:24:0x004b, B:20:0x003a), top: B:48:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void integrationCheck() {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJIntegrationCheck.integrationCheck():void");
    }

    public static void a(Context context) throws TapjoyIntegrationException {
        String str;
        if (context == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr = a;
        for (int i = 0; i < 2; i++) {
            String str2 = strArr[i];
            if (context.getPackageManager().checkPermission(str2, context.getPackageName()) != 0) {
                arrayList.add(str2);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            str = TJAdUnitConstants.String.PERMISSION;
        } else {
            str = "permissions";
        }
        throw new TapjoyIntegrationException("Missing " + str + " in AndroidManifest: " + arrayList);
    }

    public static void a(ActivityInfo activityInfo) throws TapjoyIntegrationException {
        String str;
        List list = b;
        if (list.contains(activityInfo.name)) {
            int iIndexOf = list.indexOf(activityInfo.name);
            try {
                Class.forName((String) list.get(iIndexOf));
                ArrayList arrayList = new ArrayList();
                if ((activityInfo.configChanges & 128) != 128) {
                    arrayList.add("orientation");
                }
                if ((activityInfo.configChanges & 32) != 32) {
                    arrayList.add("keyboardHidden");
                }
                if (!arrayList.isEmpty()) {
                    if (arrayList.size() == 1) {
                        str = "property is";
                    } else {
                        str = "properties are";
                    }
                    throw new TapjoyIntegrationException(arrayList + " " + str + " not specified in AndroidManifest configChanges for " + list.get(iIndexOf));
                }
                if ((activityInfo.flags & 512) == 512) {
                    if ((activityInfo.configChanges & 1024) != 1024) {
                        TapjoyLog.w("WARNING -- screenSize property is not specified in AndroidManifest configChanges for " + list.get(iIndexOf));
                    }
                    if ((activityInfo.configChanges & 512) != 512) {
                        TapjoyLog.w("WARNING -- uiMode property is not specified in AndroidManifest configChanges for " + list.get(iIndexOf));
                        return;
                    }
                    return;
                }
                throw new TapjoyIntegrationException("'hardwareAccelerated' property not specified in AndroidManifest for " + list.get(iIndexOf));
            } catch (ClassNotFoundException unused) {
                throw new TapjoyIntegrationException("[ClassNotFoundException] Could not find dependency class " + b.get(iIndexOf));
            }
        }
    }
}
