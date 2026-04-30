package p039L11;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.resource.bitmap.IL1Iii;
import p143l1IIi1.lL;
import p266.iILLL1;
import p266.lLi1LL;

/* JADX INFO: renamed from: L11丨.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class LlLLL implements iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f22043IL1Iii;

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public lL IL1Iii(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, lLi1LL lli1ll) {
        return this.f22043IL1Iii.m4269IL(parcelFileDescriptor, i, i2, lli1ll);
    }

    public final boolean Ilil(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    public LlLLL(IL1Iii iL1Iii) {
        this.f22043IL1Iii = iL1Iii;
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(ParcelFileDescriptor parcelFileDescriptor, lLi1LL lli1ll) {
        if (Ilil(parcelFileDescriptor) && this.f22043IL1Iii.Lil(parcelFileDescriptor)) {
            return true;
        }
        return false;
    }
}
