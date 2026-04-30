package com.example.mvvm.utils;

import android.content.Context;
import android.text.TextUtils;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/example/mvvm/utils/VpnCheckUtil;", "", "<init>", "()V", "isWifiProxy", "", "mContext", "Landroid/content/Context;", "isVpnUsed", "()Z", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VpnCheckUtil {

    @NotNull
    public static final VpnCheckUtil INSTANCE = new VpnCheckUtil();

    public final boolean isVpnUsed() {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            String name = "";
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (networkInterface.isUp()) {
                    name = networkInterface.getName();
                }
                if (StringsKt.contains$default((CharSequence) name, (CharSequence) "tun", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) name, (CharSequence) "ppp", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) name, (CharSequence) "pptp", false, 2, (Object) null)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean isWifiProxy(@Nullable Context mContext) {
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        if (property2 == null) {
            property2 = "-1";
        }
        return (TextUtils.isEmpty(property) || Integer.parseInt(property2) == -1) ? false : true;
    }

    private VpnCheckUtil() {
    }
}
