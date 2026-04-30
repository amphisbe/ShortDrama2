package p047LII1;

import I1i.Ll1;
import IIi1II.IL1Iii;
import L1li1.lL;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.nio.charset.Charset;
import p116il1L.L11;
import p116il1L.L111;
import p123iliiL.I1I;
import p123iliiL.IiL;
import p123iliiL.InterfaceC3397il;
import p218L1l.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f22545IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IiL f22546ILil;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final ILL f22543I1I = new ILL();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final String f1423IL = m2040IL("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final String f22544Ilil = m2040IL("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final IiL f1424lLi1LL = new IiL() { // from class: LI丨I1.IL1Iii
        @Override // p123iliiL.IiL
        public final Object apply(Object obj) {
            return ILil.f22543I1I.m15800ill((CrashlyticsReport) obj).getBytes(Charset.forName("UTF-8"));
        }
    };

    public Task I1I(L111 l111, boolean z) {
        return this.f22545IL1Iii.m2046L11I(l111, z).getTask();
    }

    public ILil(lLi1LL lli1ll, IiL iiL) {
        this.f22545IL1Iii = lli1ll;
        this.f22546ILil = iiL;
    }

    public static ILil ILil(Context context, Ll1 ll1, L11 l112) {
        lL.m1675lLi1LL(context);
        InterfaceC3397il interfaceC3397ilM1676iILLL1 = lL.I1I().m1676iILLL1(new IL1Iii(f1423IL, f22544Ilil));
        I1I i1iILil = I1I.ILil("json");
        IiL iiL = f1424lLi1LL;
        return new ILil(new lLi1LL(interfaceC3397ilM1676iILLL1.IL1Iii("FIREBASE_CRASHLYTICS_REPORT", CrashlyticsReport.class, i1iILil, iiL), ll1.IL1Iii(), l112), iiL);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m2040IL(String str, String str2) {
        int length = str.length() - str2.length();
        if (length >= 0 && length <= 1) {
            StringBuilder sb = new StringBuilder(str.length() + str2.length());
            for (int i = 0; i < str.length(); i++) {
                sb.append(str.charAt(i));
                if (str2.length() > i) {
                    sb.append(str2.charAt(i));
                }
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("Invalid input received");
    }
}
