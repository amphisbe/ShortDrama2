package p222LI;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: 丨LI丨.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f33411IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f33412ILil;

    public lLi1LL(@NotNull JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.f33411IL1Iii = json.getInt("Day");
        this.f33412ILil = json.getInt("Coins");
    }
}
