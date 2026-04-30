package LLl;

import android.content.Context;
import com.novelah.net.response.SignInListResponse;
import com.novelah.storyon.R$layout;
import java.util.List;
import p072L1ILII.IL1Iii;

/* JADX INFO: renamed from: LLl.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C1267il implements IL1Iii {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public SignInListResponse f1649L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f1650ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public List f1651;

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
    public boolean IL1Iii(String str, int i) {
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013f  */
    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ILil(com.zhy.adapter.recyclerview.base.ViewHolder r18, java.lang.String r19, int r20) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: LLl.C1267il.ILil(com.zhy.adapter.recyclerview.base.ViewHolder, java.lang.String, int):void");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2288lLi1LL(SignInListResponse signInListResponse) {
        this.f1649L11 = signInListResponse;
    }

    public C1267il(Context context, List list, SignInListResponse signInListResponse) {
        this.f1650ill = context;
        this.f1651 = list;
        this.f1649L11 = signInListResponse;
    }

    @Override // p072L1ILII.IL1Iii
    public int I1I() {
        return R$layout.item_sign_in_layout;
    }
}
