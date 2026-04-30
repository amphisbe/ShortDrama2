package iiiL;

import java.util.Enumeration;

/* JADX INFO: renamed from: iiiL.ILL丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ILLIi implements Enumeration {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii f30203IL1Iii;

    /* JADX INFO: renamed from: iiiL.ILL丨Ii$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Object f30204IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public IL1Iii f30205ILil;

        public IL1Iii(Object obj) {
            this.f30204IL1Iii = obj;
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f30203IL1Iii != null;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        IL1Iii iL1Iii = this.f30203IL1Iii;
        Object obj = iL1Iii.f30204IL1Iii;
        this.f30203IL1Iii = iL1Iii.f30205ILil;
        return obj;
    }

    public ILLIi(IL1Iii iL1Iii) {
        this.f30203IL1Iii = iL1Iii;
    }
}
