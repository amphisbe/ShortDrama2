package LI1;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f22364IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f22365ILil;

    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f22366IL1Iii = new ArrayList();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final List f22367ILil = new ArrayList();

        public ILil I1I() {
            return new ILil(this, null);
        }

        public IL1Iii IL1Iii(Locale locale) {
            this.f22367ILil.add(locale);
            return this;
        }

        public IL1Iii ILil(String str) {
            this.f22366IL1Iii.add(str);
            return this;
        }

        public /* synthetic */ IL1Iii(iILLL1 iilll1) {
        }
    }

    public static IL1Iii IL1Iii() {
        return new IL1Iii(null);
    }

    public String toString() {
        return String.format("SplitInstallRequest{modulesNames=%s,languages=%s}", this.f22364IL1Iii, this.f22365ILil);
    }

    public /* synthetic */ ILil(IL1Iii iL1Iii, IiL iiL) {
        this.f22364IL1Iii = new ArrayList(iL1Iii.f22366IL1Iii);
        this.f22365ILil = new ArrayList(iL1Iii.f22367ILil);
    }
}
