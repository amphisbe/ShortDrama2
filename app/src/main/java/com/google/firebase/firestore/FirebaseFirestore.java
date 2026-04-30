package com.google.firebase.firestore;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.firestore.lLi1LL;
import p221LIL1li.iILLL1;
import p221LIL1li.lLi1LL;
import p246ii111i.IL;
import p246ii111i.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class FirebaseFirestore {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final iIli.IL1Iii f27100I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f27101IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Context f27103ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final p246ii111i.IL1Iii f27104Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f7496IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final iIlLiL f7497IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final p134iLiiI.I1I f7498Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final IL1Iii f7499L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final com.google.firebase.lLi1LL f7500iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final p246ii111i.IL1Iii f7501lLi1LL;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final iILLL1 f27102ILL = new iILLL1(new lLi1LL() { // from class: com.google.firebase.firestore.I丨L
    });

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public lLi1LL f7502il = new lLi1LL.ILil().m6691lLi1LL();

    public interface IL1Iii {
    }

    public static FirebaseFirestore I1I(com.google.firebase.lLi1LL lli1ll) {
        return m6688IL(lli1ll, "(default)");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static FirebaseFirestore m6688IL(com.google.firebase.lLi1LL lli1ll, String str) {
        iILLL1.ILil(lli1ll, "Provided FirebaseApp must not be null.");
        iILLL1.ILil(str, "Provided database name must not be null.");
        L11I l11i = (L11I) lli1ll.m6756il(L11I.class);
        iILLL1.ILil(l11i, "Firestore component is not present.");
        return l11i.IL1Iii(str);
    }

    public FirebaseFirestore(Context context, iIli.IL1Iii iL1Iii, String str, p246ii111i.IL1Iii iL1Iii2, p246ii111i.IL1Iii iL1Iii3, p221LIL1li.lLi1LL lli1ll, com.google.firebase.lLi1LL lli1ll2, IL1Iii iL1Iii4, p134iLiiI.I1I i1i) {
        this.f27103ILil = (Context) iILLL1.IL1Iii(context);
        this.f27100I1I = (iIli.IL1Iii) iILLL1.IL1Iii((iIli.IL1Iii) iILLL1.IL1Iii(iL1Iii));
        this.f7497IiL = new iIlLiL(iL1Iii);
        this.f7496IL = (String) iILLL1.IL1Iii(str);
        this.f27104Ilil = (p246ii111i.IL1Iii) iILLL1.IL1Iii(iL1Iii2);
        this.f7501lLi1LL = (p246ii111i.IL1Iii) iILLL1.IL1Iii(iL1Iii3);
        this.f27101IL1Iii = (p221LIL1li.lLi1LL) iILLL1.IL1Iii(lli1ll);
        this.f7500iILLL1 = lli1ll2;
        this.f7499L11I = iL1Iii4;
        this.f7498Ll1 = i1i;
    }

    public static com.google.firebase.lLi1LL IL1Iii() {
        com.google.firebase.lLi1LL lli1llM6748lIiI = com.google.firebase.lLi1LL.m6748lIiI();
        if (lli1llM6748lIiI != null) {
            return lli1llM6748lIiI;
        }
        throw new IllegalStateException("You must call FirebaseApp.initializeApp first.");
    }

    public static FirebaseFirestore ILil() {
        return m6688IL(IL1Iii(), "(default)");
    }

    public static FirebaseFirestore Ilil(String str) {
        return m6688IL(IL1Iii(), str);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static FirebaseFirestore m6689lLi1LL(Context context, com.google.firebase.lLi1LL lli1ll, Ilii.ILil iLil, Ilii.ILil iLil2, String str, IL1Iii iL1Iii, p134iLiiI.I1I i1i) {
        String strIlil = lli1ll.LlLI1().Ilil();
        if (strIlil != null) {
            return new FirebaseFirestore(context, iIli.IL1Iii.ILil(strIlil, str), lli1ll.Lil(), new IiL(iLil), new IL(iLil2), new p221LIL1li.lLi1LL() { // from class: com.google.firebase.firestore.I1I
            }, lli1ll, iL1Iii, i1i);
        }
        throw new IllegalArgumentException("FirebaseOptions.getProjectId() cannot be null");
    }

    @Keep
    public static void setClientLanguage(@NonNull String str) {
        p134iLiiI.ILil.IL1Iii(str);
    }
}
