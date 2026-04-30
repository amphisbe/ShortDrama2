package p156lL1Ll;

import Liil.iIi1;
import org.greenrobot.eclipse.jdt.internal.core.nd.db.IndexException;
import org.greenrobot.eclipse.jdt.internal.core.nd.field.StructDef;

/* JADX INFO: renamed from: lL1丨Ll.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class L11I extends ILL implements I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final StructDef f31115I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final iIi1 f31116ILil;

    static {
        StructDef structDefI11li1 = StructDef.I11li1(L11I.class, ILL.f31100IL1Iii);
        f31115I1I = structDefI11li1;
        f31116ILil = structDefI11li1.m15185lIiI();
        structDefI11li1.llliI();
    }

    public static L11I IL1Iii(IiL iiL, long j) {
        if (j == 0) {
            return null;
        }
        try {
            return iiL.m12936il(j, f31116ILil.Ilil(iiL, j));
        } catch (IndexException e) {
            iiL.Ilil().IL1Iii(f31116ILil, j).m12937IL(e);
            throw e;
        }
    }
}
