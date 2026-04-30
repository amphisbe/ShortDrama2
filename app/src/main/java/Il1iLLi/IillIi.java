package Il1iLLi;

import java.lang.reflect.Field;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;

/* JADX INFO: renamed from: Il1iLLi.丨IillIi, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IillIi extends AbstractC3741ILl {

    /* JADX INFO: renamed from: II丨L, reason: contains not printable characters */
    public AbstractC3741ILl f476IIL;

    /* JADX INFO: renamed from: 丨LlI丨1, reason: contains not printable characters */
    public int f477LlI1;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨IiIi */
    public void mo587IiIi(ILil[] iLilArr, boolean z) {
    }

    /* JADX INFO: renamed from: i丨li丨, reason: contains not printable characters */
    public static String m835ili(int i) {
        try {
            String name = li.class.getName();
            int iLastIndexOf = name.lastIndexOf(46);
            if (iLastIndexOf >= 0) {
                name = name.substring(iLastIndexOf + 1);
            }
            for (Field field : li.class.getFields()) {
                if (field.getType().equals(Integer.TYPE) && field.getInt(li.class) == i) {
                    return String.valueOf(name) + FilenameUtils.EXTENSION_SEPARATOR + field.getName();
                }
            }
            return "unknown";
        } catch (IllegalAccessException unused) {
            return "unknown";
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean L1iI1(int i) {
        AbstractC3741ILl abstractC3741ILl = this.f476IIL;
        if (abstractC3741ILl != null) {
            return abstractC3741ILl.L1iI1(i);
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIl丨丨L */
    public char[] mo550LIIlL() {
        char[][] cArr = this.f32435l1;
        if (cArr.length == 0) {
            return null;
        }
        return cArr[cArr.length - 1];
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: lI丨lii */
    public int mo605lIlii() {
        return this.f477LlI1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil llI() {
        return this.f476IIL;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(10);
        stringBuffer.append("ProblemType:[compoundName=");
        char[][] cArr = this.f32435l1;
        stringBuffer.append(cArr == null ? "<null>" : new String(p046LIIi.ILil.Lil(cArr, FilenameUtils.EXTENSION_SEPARATOR)));
        stringBuffer.append("][problemID=");
        stringBuffer.append(m835ili(this.f477LlI1));
        stringBuffer.append("][closestMatch=");
        AbstractC3741ILl abstractC3741ILl = this.f476IIL;
        stringBuffer.append(abstractC3741ILl != null ? abstractC3741ILl.toString() : "<null>");
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨1ILLL1, reason: contains not printable characters */
    public AbstractC3741ILl m8361ILLL1() {
        return this.f476IIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo598(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        throw new IllegalStateException();
    }

    public IillIi(char[][] cArr, AbstractC3741ILl abstractC3741ILl, int i) {
        this.f32435l1 = cArr;
        this.f476IIL = abstractC3741ILl;
        if (abstractC3741ILl != null) {
            this.f32434iIL = abstractC3741ILl.f32434iIL;
        }
        this.f477LlI1 = i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨lL */
    public char[] mo520lL() {
        return iIi1();
    }
}
