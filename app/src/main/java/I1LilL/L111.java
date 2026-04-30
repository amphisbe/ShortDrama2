package I1LilL;

import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: I1LilL.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class L111 implements lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Set f21112I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Set f21113IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Set f21114ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Set f21115Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Set f112IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final lLi1LL f113iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Set f114lLi1LL;

    @Override // I1LilL.lLi1LL
    public /* synthetic */ Set Ilil(Class cls) {
        return IL.m149lLi1LL(this, cls);
    }

    /* JADX INFO: renamed from: I1LilL.L11丨丨丨1$IL1Iii */
    public static class IL1Iii implements LLL1.I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Set f21116IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final LLL1.I1I f21117ILil;

        public IL1Iii(Set set, LLL1.I1I i1i) {
            this.f21116IL1Iii = set;
            this.f21117ILil = i1i;
        }
    }

    @Override // I1LilL.lLi1LL
    public Object I1I(LL1IL ll1il) {
        if (this.f21113IL1Iii.contains(ll1il)) {
            return this.f113iILLL1.I1I(ll1il);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", ll1il));
    }

    @Override // I1LilL.lLi1LL
    public Object IL1Iii(Class cls) {
        if (!this.f21113IL1Iii.contains(LL1IL.ILil(cls))) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object objIL1Iii = this.f113iILLL1.IL1Iii(cls);
        return !cls.equals(LLL1.I1I.class) ? objIL1Iii : new IL1Iii(this.f114lLi1LL, (LLL1.I1I) objIL1Iii);
    }

    @Override // I1LilL.lLi1LL
    public Ilii.I1I ILil(LL1IL ll1il) {
        if (this.f21115Ilil.contains(ll1il)) {
            return this.f113iILLL1.ILil(ll1il);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", ll1il));
    }

    @Override // I1LilL.lLi1LL
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Set mo151IL(LL1IL ll1il) {
        if (this.f112IL.contains(ll1il)) {
            return this.f113iILLL1.mo151IL(ll1il);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", ll1il));
    }

    @Override // I1LilL.lLi1LL
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Ilii.I1I mo152IiL(LL1IL ll1il) {
        if (this.f21114ILil.contains(ll1il)) {
            return this.f113iILLL1.mo152IiL(ll1il);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", ll1il));
    }

    @Override // I1LilL.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Ilii.ILil mo155lLi1LL(LL1IL ll1il) {
        if (this.f21112I1I.contains(ll1il)) {
            return this.f113iILLL1.mo155lLi1LL(ll1il);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", ll1il));
    }

    public L111(I1I i1i, lLi1LL lli1ll) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (iIi1 iii1 : i1i.m139iILLL1()) {
            if (iii1.Ilil()) {
                if (iii1.m174iILLL1()) {
                    hashSet4.add(iii1.I1I());
                } else {
                    hashSet.add(iii1.I1I());
                }
            } else if (iii1.m173IL()) {
                hashSet3.add(iii1.I1I());
            } else if (iii1.m174iILLL1()) {
                hashSet5.add(iii1.I1I());
            } else {
                hashSet2.add(iii1.I1I());
            }
        }
        if (!i1i.ILL().isEmpty()) {
            hashSet.add(LL1IL.ILil(LLL1.I1I.class));
        }
        this.f21113IL1Iii = Collections.unmodifiableSet(hashSet);
        this.f21114ILil = Collections.unmodifiableSet(hashSet2);
        this.f21112I1I = Collections.unmodifiableSet(hashSet3);
        this.f112IL = Collections.unmodifiableSet(hashSet4);
        this.f21115Ilil = Collections.unmodifiableSet(hashSet5);
        this.f114lLi1LL = i1i.ILL();
        this.f113iILLL1 = lli1ll;
    }

    @Override // I1LilL.lLi1LL
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Ilii.ILil mo153L11I(Class cls) {
        return mo155lLi1LL(LL1IL.ILil(cls));
    }

    @Override // I1LilL.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Ilii.I1I mo154iILLL1(Class cls) {
        return mo152IiL(LL1IL.ILil(cls));
    }
}
