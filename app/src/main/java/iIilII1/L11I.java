package iIilII1;

import p048LIl.Ll1;

/* JADX INFO: renamed from: iIilII1.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class L11I extends IL1Iii {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final int f15238L11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final int f15239;

    public L11I() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // iIilII1.ILL
    public void removeCallback(InterfaceC3360il interfaceC3360il) {
    }

    public L11I(int i, int i2) {
        this.f15239 = i;
        this.f15238L11 = i2;
    }

    @Override // iIilII1.ILL
    public final void getSize(InterfaceC3360il interfaceC3360il) {
        if (Ll1.I11li1(this.f15239, this.f15238L11)) {
            interfaceC3360il.mo10157IL(this.f15239, this.f15238L11);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f15239 + " and height: " + this.f15238L11 + ", either provide dimensions in the constructor or call override()");
    }
}
