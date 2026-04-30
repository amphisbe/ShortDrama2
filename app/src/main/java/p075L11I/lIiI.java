package p075L11I;

import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: L丨1丨1丨I.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lIiI implements InterfaceC1305ILl, ILL {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f2341IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final MergePaths f2342lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Path f23417IL1Iii = new Path();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Path f23418ILil = new Path();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Path f23416I1I = new Path();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final List f23419Ilil = new ArrayList();

    @Override // p075L11I.I1I
    public void Ilil(List list, List list2) {
        for (int i = 0; i < this.f23419Ilil.size(); i++) {
            ((InterfaceC1305ILl) this.f23419Ilil.get(i)).Ilil(list, list2);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m2765IL() {
        for (int i = 0; i < this.f23419Ilil.size(); i++) {
            this.f23416I1I.addPath(((InterfaceC1305ILl) this.f23419Ilil.get(i)).getPath());
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I.lIi丨I$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f23420IL1Iii;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            f23420IL1Iii = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23420IL1Iii[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23420IL1Iii[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23420IL1Iii[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23420IL1Iii[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // p075L11I.InterfaceC1305ILl
    public Path getPath() {
        this.f23416I1I.reset();
        if (this.f2342lLi1LL.m3690IL()) {
            return this.f23416I1I;
        }
        int i = IL1Iii.f23420IL1Iii[this.f2342lLi1LL.ILil().ordinal()];
        if (i == 1) {
            m2765IL();
        } else if (i == 2) {
            m2766lLi1LL(Path.Op.UNION);
        } else if (i == 3) {
            m2766lLi1LL(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            m2766lLi1LL(Path.Op.INTERSECT);
        } else if (i == 5) {
            m2766lLi1LL(Path.Op.XOR);
        }
        return this.f23416I1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m2766lLi1LL(Path.Op op) {
        this.f23418ILil.reset();
        this.f23417IL1Iii.reset();
        for (int size = this.f23419Ilil.size() - 1; size >= 1; size--) {
            InterfaceC1305ILl interfaceC1305ILl = (InterfaceC1305ILl) this.f23419Ilil.get(size);
            if (interfaceC1305ILl instanceof IL) {
                IL il2 = (IL) interfaceC1305ILl;
                List listM2759il = il2.m2759il();
                for (int size2 = listM2759il.size() - 1; size2 >= 0; size2--) {
                    Path path = ((InterfaceC1305ILl) listM2759il.get(size2)).getPath();
                    path.transform(il2.ILL());
                    this.f23418ILil.addPath(path);
                }
            } else {
                this.f23418ILil.addPath(interfaceC1305ILl.getPath());
            }
        }
        InterfaceC1305ILl interfaceC1305ILl2 = (InterfaceC1305ILl) this.f23419Ilil.get(0);
        if (interfaceC1305ILl2 instanceof IL) {
            IL il3 = (IL) interfaceC1305ILl2;
            List listM2759il2 = il3.m2759il();
            for (int i = 0; i < listM2759il2.size(); i++) {
                Path path2 = ((InterfaceC1305ILl) listM2759il2.get(i)).getPath();
                path2.transform(il3.ILL());
                this.f23417IL1Iii.addPath(path2);
            }
        } else {
            this.f23417IL1Iii.set(interfaceC1305ILl2.getPath());
        }
        this.f23416I1I.op(this.f23417IL1Iii, this.f23418ILil, op);
    }

    public lIiI(MergePaths mergePaths) {
        this.f2341IL = mergePaths.I1I();
        this.f2342lLi1LL = mergePaths;
    }

    @Override // p075L11I.ILL
    public void ILil(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            I1I i1i = (I1I) listIterator.previous();
            if (i1i instanceof InterfaceC1305ILl) {
                this.f23419Ilil.add((InterfaceC1305ILl) i1i);
                listIterator.remove();
            }
        }
    }
}
