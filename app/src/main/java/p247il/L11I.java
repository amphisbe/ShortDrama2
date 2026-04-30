package p247il;

import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨il.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class L11I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f33623I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f33624IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f33625ILil;

    public List I1I() {
        return this.f33625ILil;
    }

    public List IL1Iii() {
        return this.f33624IL1Iii;
    }

    public List ILil() {
        return this.f33623I1I;
    }

    public L11I(List list) {
        this.f33623I1I = list;
        this.f33624IL1Iii = new ArrayList(list.size());
        this.f33625ILil = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.f33624IL1Iii.add(((Mask) list.get(i)).ILil().IL1Iii());
            this.f33625ILil.add(((Mask) list.get(i)).I1I().IL1Iii());
        }
    }
}
