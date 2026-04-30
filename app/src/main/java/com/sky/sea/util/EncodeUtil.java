package com.sky.sea.util;

import android.content.Context;
import com.example.mvvm.baseNet.NetHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1961iIl.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0086 J.\u0010\u000b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005¨\u0006\f"}, d2 = {"Lcom/sky/sea/util/EncodeUtil;", "", "<init>", "()V", "authJsonJNI", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "jsonstr", "jstr", "tokenstr", "getauthJson", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EncodeUtil {

    @NotNull
    public static final EncodeUtil INSTANCE = new EncodeUtil();

    @NotNull
    public final native String authJsonJNI(@Nullable Context context, @Nullable String jsonstr, @Nullable String jstr, @Nullable String tokenstr);

    static {
        try {
            try {
                System.loadLibrary("native-lib");
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            ILil.IL1Iii(NetHelper.INSTANCE.getmContext(), "native-lib");
        }
    }

    @NotNull
    public final String getauthJson(@Nullable Context context, @Nullable String jsonstr, @Nullable String jstr, @Nullable String tokenstr) {
        if (context == null || jstr == null || tokenstr == null) {
            return NetHelper.INSTANCE.getRuitKey();
        }
        String strAuthJsonJNI = authJsonJNI(context, jsonstr, jstr, tokenstr);
        if (Intrinsics.areEqual(strAuthJsonJNI, "error")) {
            return strAuthJsonJNI;
        }
        String strSubstring = strAuthJsonJNI.substring(0, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private EncodeUtil() {
    }
}
