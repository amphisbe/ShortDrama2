package org.greenrobot.eclipse.jdt.core;

import p165lil.InterfaceC1101;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.core.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C1114IL1Iii implements lIiI {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1101 f32188I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f32190ILil;

        @Override // org.greenrobot.eclipse.jdt.core.lIiI
        public Lil[] IL1Iii() {
            return new Lil[0];
        }

        public C1114IL1Iii(String str, InterfaceC1101 interfaceC1101) {
            this.f32190ILil = str;
            this.f32188I1I = interfaceC1101;
        }

        @Override // org.greenrobot.eclipse.jdt.core.lIiI
        public String getDescription() {
            return this.f32190ILil;
        }

        public String toString() {
            return getDescription();
        }
    }

    public abstract void I1I(InterfaceC1101 interfaceC1101, LlLLL llLLL);

    public String IL1Iii(InterfaceC1101 interfaceC1101, LlLLL llLLL) {
        return interfaceC1101.l1Lll().toString();
    }

    public lIiI ILil(InterfaceC1101 interfaceC1101, LlLLL llLLL) {
        return new C1114IL1Iii(IL1Iii(interfaceC1101, llLLL), interfaceC1101);
    }
}
