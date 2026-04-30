package org.greenrobot.eclipse.jdt.internal.core;

import iiiL.AbstractC3380i;
import iiiL.Li1l;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.core.lliiI1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C1121 extends AbstractC3380i implements lliiI1 {

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final lliiI1[] f18819ili11 = new lliiI1[0];

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f32771i1;

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 15;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return AbstractJsonLexerKt.END_LIST;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.core.iILLl
    public String IL1Iii() {
        return this.f32771i1;
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (obj instanceof C1121) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨丨l丨1L */
    public void mo10473l1L(StringBuffer stringBuffer) {
        stringBuffer.append(Typography.less);
        stringBuffer.append(IL1Iii());
        stringBuffer.append(Typography.greater);
    }

    public C1121(LlLI1 llLI1, String str) {
        super(llLI1);
        this.f32771i1 = str;
    }

    @Override // org.greenrobot.eclipse.jdt.core.lliiI1
    public String[] getBounds() {
        return p046LIIi.ILil.I1(((Li1l) m15092IIiI()).f15582lliiI1);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ili丨 */
    public org.greenrobot.eclipse.jdt.core.ILL mo10345ili() {
        return ((LlLI1) getParent()).mo10345ili();
    }
}
