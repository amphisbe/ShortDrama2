package iiiL;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.core.IIiI;

/* JADX INFO: renamed from: iiiL.l丨丨i11, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class AbstractC3379li11 extends AbstractC3380i implements org.greenrobot.eclipse.jdt.core.LL1IL {
    public boolean LiL1() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return AbstractJsonLexerKt.BEGIN_LIST;
    }

    public AbstractC3379li11(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1) {
        super(llLI1);
    }

    @Override // org.greenrobot.eclipse.jdt.core.LL1IL
    public int getFlags() {
        return ((iIilII1) m15092IIiI()).getModifiers();
    }

    public IIiI iIi1() {
        org.greenrobot.eclipse.jdt.core.I11L i11l = (org.greenrobot.eclipse.jdt.internal.core.LlLI1) getParent();
        if (i11l.mo103301iIl() == 7) {
            return (IIiI) i11l;
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ili丨 */
    public org.greenrobot.eclipse.jdt.core.ILL mo10345ili() {
        org.greenrobot.eclipse.jdt.core.I11L parent = getParent();
        while (parent instanceof org.greenrobot.eclipse.jdt.core.LL1IL) {
            parent = parent.getParent();
        }
        if (parent instanceof org.greenrobot.eclipse.jdt.core.ILL) {
            return (org.greenrobot.eclipse.jdt.core.ILL) parent;
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ll丨I11I */
    public boolean mo10357llI11I() {
        if (mo10345ili() != null) {
            return true;
        }
        return false;
    }
}
