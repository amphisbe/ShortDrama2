package iI1ILI;

import freemarker.template.I11li1;
import freemarker.template.IIi;
import freemarker.template.InterfaceC1031;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.InterfaceC3346lIII;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.LL1IL;
import freemarker.template.LlLLL;
import freemarker.template.iIi1;
import freemarker.template.l;
import freemarker.template.lIlii;
import java.rmi.Remote;
import java.rmi.server.UnicastRemoteObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class I1I extends UnicastRemoteObject implements Remote {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final L111 f29916IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f29917ILil;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public static int IL1Iii(L111 l111) {
        int i;
        int i2;
        ?? r0 = l111 instanceof LIll;
        int i3 = r0;
        if (l111 instanceof IIi) {
            i3 = r0 + 2;
        }
        int i4 = i3;
        if (l111 instanceof I11li1) {
            i4 = i3 + 4;
        }
        int i5 = i4;
        if (l111 instanceof lIlii) {
            i5 = i4 + 8;
        }
        int i6 = i5;
        if (l111 instanceof InterfaceC3345ill) {
            i6 = i5 + 16;
        }
        int i7 = i6;
        if (l111 instanceof iIi1) {
            i7 = i6 + 32;
        }
        if (l111 instanceof LlLLL) {
            i = i7 + 128;
        } else {
            i = i7;
            if (l111 instanceof l) {
                i = i7 + 64;
            }
        }
        if (l111 instanceof LL1IL) {
            i2 = i + 512;
        } else {
            i2 = i;
            if (l111 instanceof InterfaceC3346lIII) {
                i2 = i + 256;
            }
        }
        return l111 instanceof InterfaceC1031 ? i2 + 1024 : i2;
    }

    public I1I(L111 l111, int i) {
        this.f29916IL1Iii = l111;
        this.f29917ILil = IL1Iii(l111) + i;
    }
}
