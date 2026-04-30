package org.greenrobot.eclipse.jdt.internal.core;

import org.greenrobot.eclipse.jdt.core.C1;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import p165lil.InterfaceC1101;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C3747il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public lIlii f32766IL1Iii;

    public void IL1Iii() {
        org.greenrobot.eclipse.jdt.core.Lil[] lilArr;
        InterfaceC1101 interfaceC1101;
        C1 c1;
        try {
            JavaModelManager.LlLI1 llLI1I1LilL = this.f32766IL1Iii.I1LilL();
            synchronized (llLI1I1LilL) {
                lilArr = llLI1I1LilL.f32682I1I;
                interfaceC1101 = llLI1I1LilL.f18718Ll1;
                c1 = llLI1I1LilL.f32686Ilil;
            }
            this.f32766IL1Iii.l1ILIl(false, true, false);
            if (!c1.I1I()) {
                this.f32766IL1Iii.m15138IlILil(c1);
            }
            this.f32766IL1Iii.l1ILIl(false, false, true);
            this.f32766IL1Iii.l1ILIl(false, false, false);
            if (lilArr == lIlii.f18782ili11 || interfaceC1101 == null) {
                return;
            }
            for (org.greenrobot.eclipse.jdt.core.Lil lil : lilArr) {
                C1 c1M14966LlIl = ClasspathEntry.m14966LlIl(this.f32766IL1Iii, lil, false, false);
                if (!c1M14966LlIl.I1I()) {
                    this.f32766IL1Iii.m15138IlILil(c1M14966LlIl);
                }
            }
            C1 c1M14976 = ClasspathEntry.m14976(this.f32766IL1Iii, lilArr, interfaceC1101);
            if (c1M14976.getCode() != 0) {
                this.f32766IL1Iii.m15138IlILil(c1M14976);
            }
        } catch (JavaModelException unused) {
            this.f32766IL1Iii.L1iI1();
            throw null;
        }
    }

    public C3747il(lIlii lilii) {
        this.f32766IL1Iii = lilii;
    }
}
