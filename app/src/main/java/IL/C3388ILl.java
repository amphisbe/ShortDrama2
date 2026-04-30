package il;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import lLi.lIlii;

/* JADX INFO: renamed from: il.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C3388ILl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public lIiI f30314I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public lIlii.ILil f30315IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public AppMeasurementSdk f30316ILil;

    public C3388ILl(AppMeasurementSdk appMeasurementSdk, lIlii.ILil iLil) {
        this.f30315IL1Iii = iLil;
        this.f30316ILil = appMeasurementSdk;
        lIiI liii = new lIiI(this);
        this.f30314I1I = liii;
        this.f30316ILil.registerOnMeasurementEventListener(liii);
    }
}
