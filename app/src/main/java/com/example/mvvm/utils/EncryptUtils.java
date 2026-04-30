package com.example.mvvm.utils;

import android.app.Application;
import android.content.Context;
import com.example.mvvm.baseNet.NetHelper;
import com.example.mvvm.tools.LogUtil;
import com.google.gson.IL;
import com.sky.sea.util.EncodeUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/example/mvvm/utils/EncryptUtils;", "", "<init>", "()V", "Companion", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EncryptUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J(\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002¨\u0006\r"}, d2 = {"Lcom/example/mvvm/utils/EncryptUtils$Companion;", "", "<init>", "()V", "toJson", "", "originStr", "getAuthKey", AdminPermission.CONTEXT, "Landroid/content/Context;", "json", "md5str", "tokenstr", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEncryptUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EncryptUtils.kt\ncom/example/mvvm/utils/EncryptUtils$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final String getAuthKey(Context context, String json, String md5str, String tokenstr) {
            String str = EncodeUtil.INSTANCE.getauthJson(context, json, md5str, tokenstr);
            if (Intrinsics.areEqual(str, "error")) {
                return str;
            }
            try {
                String strILil = IlLlL.ILil.ILil(md5str, str);
                Intrinsics.checkNotNull(strILil);
                return strILil;
            } catch (Exception unused) {
                return "error";
            }
        }

        @NotNull
        public final String toJson(@NotNull String originStr) {
            String userId;
            Intrinsics.checkNotNullParameter(originStr, "originStr");
            com.google.gson.I1I i1iILil = new IL().Ilil().m6871IL(new iiLIL.IL1Iii<Map<String, ? extends Object>>() { // from class: com.example.mvvm.utils.EncryptUtils$Companion$toJson$gson$1
            }.getType(), new C1863il()).I1I().ILil();
            Map map = (Map) i1iILil.m6856lIiI(originStr, new iiLIL.IL1Iii<Map<String, ? extends Object>>() { // from class: com.example.mvvm.utils.EncryptUtils$Companion$toJson$map$1
            }.getType());
            Intrinsics.checkNotNull(map);
            map.put("Key", "0");
            AppUtils appUtils = AppUtils.INSTANCE;
            map.put("userid", appUtils.getUserId());
            String strI11li1 = i1iILil.I11li1(map);
            if (!map.containsKey("userid") || (userId = appUtils.getUserId()) == null || userId.length() == 0) {
                String strILil = IlLlL.I1I.ILil(strI11li1);
                NetHelper netHelper = NetHelper.INSTANCE;
                Application application = netHelper.getmContext();
                Intrinsics.checkNotNull(strI11li1);
                Intrinsics.checkNotNull(strILil);
                map.put("Key", getAuthKey(application, strI11li1, strILil, netHelper.getRuitKey()));
            } else {
                String strILil2 = Lil.ILil();
                if (strILil2 == null || strILil2.length() == 0) {
                    map.put("userid", "");
                    strI11li1 = i1iILil.I11li1(map);
                }
                String strILil3 = IlLlL.I1I.ILil(strI11li1);
                String strILil4 = Lil.ILil();
                if (strILil4 == null || strILil4.length() == 0) {
                    NetHelper netHelper2 = NetHelper.INSTANCE;
                    Application application2 = netHelper2.getmContext();
                    Intrinsics.checkNotNull(strI11li1);
                    Intrinsics.checkNotNull(strILil3);
                    map.put("Key", getAuthKey(application2, strI11li1, strILil3, netHelper2.getRuitKey()));
                } else {
                    Application application3 = NetHelper.INSTANCE.getmContext();
                    Intrinsics.checkNotNull(strI11li1);
                    Intrinsics.checkNotNull(strILil3);
                    String strILil5 = Lil.ILil();
                    Intrinsics.checkNotNullExpressionValue(strILil5, "getUserAppToken(...)");
                    map.put("Key", getAuthKey(application3, strI11li1, strILil3, strILil5));
                }
            }
            String strI11li12 = i1iILil.I11li1(map);
            try {
                strI11li12 = IlLlL.ILil.ILil(strI11li12, NetHelper.INSTANCE.getRuitAllDataKey());
            } catch (Exception unused) {
                LogUtil.INSTANCE.i("OruitDES 加密出了异常");
            }
            Intrinsics.checkNotNull(strI11li12);
            return strI11li12;
        }
    }
}
