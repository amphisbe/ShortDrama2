package il;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashSet;
import java.util.Set;
import lLi.lIlii;

/* JADX INFO: renamed from: il.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public AppMeasurementSdk f30317I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Set f30318IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public lIlii.ILil f30319ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ILL f15691IL;

    public Ll1(AppMeasurementSdk appMeasurementSdk, lIlii.ILil iLil) {
        this.f30319ILil = iLil;
        this.f30317I1I = appMeasurementSdk;
        ILL ill = new ILL(this);
        this.f15691IL = ill;
        this.f30317I1I.registerOnMeasurementEventListener(ill);
        this.f30318IL1Iii = new HashSet();
    }
}
