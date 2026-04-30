package io.adjoe.sdk.internal;

import android.os.Handler;
import android.os.Looper;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p034Il.iIlL1;
import p034Il.iliiL;
import p139il1Li.AbstractC1073;
import p139il1Li.I;
import p139il1Li.IIi;
import p139il1Li.InterfaceC1074;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class L11I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final iliiL f30589I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final I f30590IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f30591ILil;

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.L丨1丨1丨I$IL1Iii */
    public class IL1Iii implements InterfaceC1074 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ int f30593IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ILil f30594ILil;

        public IL1Iii(int i, ILil iLil) {
            this.f30593IL1Iii = i;
            this.f30594ILil = iLil;
        }

        @Override // p139il1Li.InterfaceC1074
        public final void IL1Iii(IIi iIi) {
            try {
                L11I l11i = L11I.this;
                l11i.m10867IL(this.f30593IL1Iii, iIi, l11i.f30589I1I, this.f30594ILil);
            } catch (Exception e) {
                iIlL1.m1231il("AdjoeBackend", "Error running results", e);
            }
        }

        @Override // p139il1Li.InterfaceC1074
        public final void onError(Exception exc) {
            iIlL1.m1231il("AdjoeBackend", "Error running results", exc);
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.L丨1丨1丨I$ILil */
    public interface ILil {
        void IL1Iii(IIi iIi, iliiL iliil) throws Exception;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m10869iILLL1(I i, IIi iIi) {
        String strIlil;
        if (iIi == null) {
            return true;
        }
        if (iIi.IL1Iii() == 406) {
            iIlL1.I1I("AdjoeBackend", "Response has code 406 (fraud), so don't retry");
            return false;
        }
        if (iIi.IL1Iii() == 403) {
            iIlL1.I1I("AdjoeBackend", "Response has code 403 (disabled SDK), so don't retry");
            return false;
        }
        if (i == null || (strIlil = i.Ilil()) == null || !strIlil.contains("payout")) {
            return !iIi.m11089IL();
        }
        iIlL1.I1I("AdjoeBackend", "Response is from a payout request, so don't retry");
        return false;
    }

    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public final void m10868IiL(int i, ILil iLil) {
        AbstractC1073.Ilil(this.f30590IL1Iii, new IL1Iii(i, iLil));
    }

    public final void Ilil(final int i, IIi iIi, final ILil iLil) {
        if (iIi == null || iIi.IL1Iii() != 425) {
            m10868IiL(i, iLil);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: I丨l.L丨lLLL
                @Override // java.lang.Runnable
                public final void run() {
                    this.f851ill.m10868IiL(i, iLil);
                }
            }, 400L);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m10867IL(int i, IIi iIi, iliiL iliil, ILil iLil) throws Exception {
        if (iIi == null || !iIi.m11089IL()) {
            i++;
        }
        if (m10869iILLL1(this.f30590IL1Iii, iIi)) {
            if (i <= ((iIi == null || iIi.IL1Iii() != 425) ? 3 : 1)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Retry ");
                sb.append(i);
                sb.append(" for network request ");
                I i2 = this.f30590IL1Iii;
                sb.append(i2 != null ? i2.Ilil() : AbstractJsonLexerKt.NULL);
                iIlL1.I1I("AdjoeBackend", sb.toString());
                Ilil(i, iIi, iLil);
                return;
            }
        }
        if (iLil != null) {
            iLil.IL1Iii(iIi, iliil);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m10870lLi1LL(ILil iLil) {
        IIi iIiM11107iILLL1;
        int i = 0;
        if (this.f30591ILil) {
            m10868IiL(0, iLil);
            return;
        }
        do {
            StringBuilder sb = new StringBuilder();
            sb.append("Retry ");
            sb.append(i);
            sb.append(" for network request ");
            I i2 = this.f30590IL1Iii;
            sb.append(i2 != null ? i2.Ilil() : AbstractJsonLexerKt.NULL);
            iIlL1.I1I("AdjoeBackend", sb.toString());
            iIiM11107iILLL1 = AbstractC1073.m11107iILLL1(this.f30590IL1Iii);
            if (!iIiM11107iILLL1.m11089IL()) {
                i++;
            }
            if (!m10869iILLL1(this.f30590IL1Iii, iIiM11107iILLL1)) {
                break;
            }
        } while (i < (iIiM11107iILLL1.IL1Iii() == 425 ? 1 : 3));
        if (iLil != null) {
            iLil.IL1Iii(iIiM11107iILLL1, this.f30589I1I);
        }
    }

    public L11I(I i, boolean z, iliiL iliil) {
        this.f30590IL1Iii = i;
        this.f30591ILil = z;
        this.f30589I1I = iliil;
    }
}
