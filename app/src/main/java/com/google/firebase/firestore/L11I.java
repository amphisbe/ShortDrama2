package com.google.firebase.firestore;

import android.content.Context;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.iILLL1;
import com.google.firebase.lLi1LL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.firebase.firestore.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class L11I implements iILLL1, FirebaseFirestore.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Context f27109I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f27110IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL f27111ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Ilii.ILil f27112Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Ilii.ILil f7503IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final p134iLiiI.I1I f7504lLi1LL;

    public synchronized FirebaseFirestore IL1Iii(String str) throws Throwable {
        try {
            try {
                FirebaseFirestore firebaseFirestoreM6689lLi1LL = (FirebaseFirestore) this.f27110IL1Iii.get(str);
                if (firebaseFirestoreM6689lLi1LL == null) {
                    firebaseFirestoreM6689lLi1LL = FirebaseFirestore.m6689lLi1LL(this.f27109I1I, this.f27111ILil, this.f7503IL, this.f27112Ilil, str, this, this.f7504lLi1LL);
                    this.f27110IL1Iii.put(str, firebaseFirestoreM6689lLi1LL);
                }
                return firebaseFirestoreM6689lLi1LL;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public L11I(Context context, lLi1LL lli1ll, Ilii.ILil iLil, Ilii.ILil iLil2, p134iLiiI.I1I i1i) {
        this.f27109I1I = context;
        this.f27111ILil = lli1ll;
        this.f7503IL = iLil;
        this.f27112Ilil = iLil2;
        this.f7504lLi1LL = i1i;
        lli1ll.m6750IiL(this);
    }
}
