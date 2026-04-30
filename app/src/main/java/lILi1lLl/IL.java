package lILi1lLl;

import Ilii.ILil;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import p2671.lLi1LL;

/* JADX INFO: renamed from: lILi1lLl.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class IL implements lILi1lLl.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final IiL f31058I1I = new ILil();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Ilii.ILil f31059IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final AtomicReference f31060ILil = new AtomicReference(null);

    /* JADX INFO: renamed from: lILi1lLl.I丨L$ILil */
    public static final class ILil implements IiL {
        public ILil() {
        }

        @Override // lILi1lLl.IiL
        public File I1I() {
            return null;
        }

        @Override // lILi1lLl.IiL
        public File IL1Iii() {
            return null;
        }

        @Override // lILi1lLl.IiL
        public CrashlyticsReport.IL1Iii ILil() {
            return null;
        }

        @Override // lILi1lLl.IiL
        public File Ilil() {
            return null;
        }

        @Override // lILi1lLl.IiL
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public File mo12882IL() {
            return null;
        }

        @Override // lILi1lLl.IiL
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public File mo12883iILLL1() {
            return null;
        }

        @Override // lILi1lLl.IiL
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public File mo12884lLi1LL() {
            return null;
        }
    }

    @Override // lILi1lLl.IL1Iii
    public boolean I1I() {
        lILi1lLl.IL1Iii iL1Iii = (lILi1lLl.IL1Iii) this.f31060ILil.get();
        return iL1Iii != null && iL1Iii.I1I();
    }

    @Override // lILi1lLl.IL1Iii
    public IiL ILil(String str) {
        lILi1lLl.IL1Iii iL1Iii = (lILi1lLl.IL1Iii) this.f31060ILil.get();
        return iL1Iii == null ? f31058I1I : iL1Iii.ILil(str);
    }

    @Override // lILi1lLl.IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public boolean mo12880IL(String str) {
        lILi1lLl.IL1Iii iL1Iii = (lILi1lLl.IL1Iii) this.f31060ILil.get();
        return iL1Iii != null && iL1Iii.mo12880IL(str);
    }

    public IL(Ilii.ILil iLil) {
        this.f31059IL1Iii = iLil;
        iLil.IL1Iii(new ILil.IL1Iii() { // from class: lILi1lLl.ILil
            @Override // Ilii.ILil.IL1Iii
            public final void IL1Iii(Ilii.I1I i1i) {
                IL.m12881lLi1LL(this.f31057IL1Iii, i1i);
            }
        });
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ void m12881lLi1LL(IL il2, Ilii.I1I i1i) {
        il2.getClass();
        iILLL1.m12885lLi1LL().ILil("Crashlytics native component now available.");
        il2.f31060ILil.set((lILi1lLl.IL1Iii) i1i.get());
    }

    @Override // lILi1lLl.IL1Iii
    public void IL1Iii(final String str, final String str2, final long j, final lLi1LL lli1ll) {
        iILLL1.m12885lLi1LL().m12889L11I("Deferring native open session: " + str);
        this.f31059IL1Iii.IL1Iii(new ILil.IL1Iii() { // from class: lILi1lLl.I1I
            @Override // Ilii.ILil.IL1Iii
            public final void IL1Iii(Ilii.I1I i1i) {
                ((IL1Iii) i1i.get()).IL1Iii(str, str2, j, lli1ll);
            }
        });
    }
}
