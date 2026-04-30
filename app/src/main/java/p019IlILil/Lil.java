package p019IlILil;

import com.google.android.play.integrity.internal.ap;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class Lil extends ap {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final /* synthetic */ ap f591L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final transient int f592ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final transient int f593;

    @Override // com.google.android.play.integrity.internal.am
    public final int b() {
        return this.f591L11.c() + this.f592ill + this.f593;
    }

    @Override // com.google.android.play.integrity.internal.am
    public final int c() {
        return this.f591L11.c() + this.f592ill;
    }

    @Override // com.google.android.play.integrity.internal.am
    public final Object[] e() {
        return this.f591L11.e();
    }

    @Override // com.google.android.play.integrity.internal.ap
    /* JADX INFO: renamed from: f */
    public final ap subList(int i, int i2) {
        ILL.I1I(i, i2, this.f593);
        int i3 = this.f592ill;
        return this.f591L11.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        ILL.IL1Iii(i, this.f593, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        return this.f591L11.get(i + this.f592ill);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f593;
    }

    public Lil(ap apVar, int i, int i2) {
        Objects.requireNonNull(apVar);
        this.f591L11 = apVar;
        this.f592ill = i;
        this.f593 = i2;
    }

    @Override // com.google.android.play.integrity.internal.ap, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
