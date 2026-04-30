package p166lilI1;

import android.net.Uri;
import com.google.android.gms.common.util.DefaultClock;
import com.google.firebase.dynamiclinks.internal.DynamicLinkData;
import p008II1LL.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILil f31353IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final DynamicLinkData f31354ILil;

    public int I1I() {
        DynamicLinkData dynamicLinkData = this.f31354ILil;
        if (dynamicLinkData == null) {
            return 0;
        }
        return dynamicLinkData.m6673iiIIi11();
    }

    public long IL1Iii() {
        DynamicLinkData dynamicLinkData = this.f31354ILil;
        if (dynamicLinkData == null) {
            return 0L;
        }
        return dynamicLinkData.m6674ili11();
    }

    public Uri ILil() {
        String strII;
        DynamicLinkData dynamicLinkData = this.f31354ILil;
        if (dynamicLinkData == null || (strII = dynamicLinkData.iI()) == null) {
            return null;
        }
        return Uri.parse(strII);
    }

    public IL1Iii(DynamicLinkData dynamicLinkData) {
        if (dynamicLinkData == null) {
            this.f31354ILil = null;
            this.f31353IL1Iii = null;
        } else {
            if (dynamicLinkData.m6674ili11() == 0) {
                dynamicLinkData.lL(DefaultClock.getInstance().currentTimeMillis());
            }
            this.f31354ILil = dynamicLinkData;
            this.f31353IL1Iii = new ILil(dynamicLinkData);
        }
    }
}
