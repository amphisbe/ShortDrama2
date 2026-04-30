package lli;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.safedk.android.analytics.brandsafety.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.greenrobot.greendao.generator.PropertyType;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class llI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f31530I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f31531IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final String f31532ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f31533ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final List f31534Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f17370IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Map f17371IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final String f17372Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f17373L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Map f17374iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Map f17375lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f17376il;

    public String I1I() {
        return this.f31533ILil;
    }

    public LL1IL IL1Iii(String str) {
        LL1IL ll1il = new LL1IL(this, str);
        this.f31534Ilil.add(ll1il);
        return ll1il;
    }

    public final void ILL() {
        HashMap map = new HashMap();
        this.f17375lLi1LL = map;
        PropertyType propertyType = PropertyType.Boolean;
        map.put(propertyType, "INTEGER");
        Map map2 = this.f17375lLi1LL;
        PropertyType propertyType2 = PropertyType.Byte;
        map2.put(propertyType2, "INTEGER");
        Map map3 = this.f17375lLi1LL;
        PropertyType propertyType3 = PropertyType.Short;
        map3.put(propertyType3, "INTEGER");
        Map map4 = this.f17375lLi1LL;
        PropertyType propertyType4 = PropertyType.Int;
        map4.put(propertyType4, "INTEGER");
        Map map5 = this.f17375lLi1LL;
        PropertyType propertyType5 = PropertyType.Long;
        map5.put(propertyType5, "INTEGER");
        Map map6 = this.f17375lLi1LL;
        PropertyType propertyType6 = PropertyType.Float;
        map6.put(propertyType6, "REAL");
        Map map7 = this.f17375lLi1LL;
        PropertyType propertyType7 = PropertyType.Double;
        map7.put(propertyType7, "REAL");
        Map map8 = this.f17375lLi1LL;
        PropertyType propertyType8 = PropertyType.String;
        map8.put(propertyType8, "TEXT");
        Map map9 = this.f17375lLi1LL;
        PropertyType propertyType9 = PropertyType.ByteArray;
        map9.put(propertyType9, "BLOB");
        Map map10 = this.f17375lLi1LL;
        PropertyType propertyType10 = PropertyType.Date;
        map10.put(propertyType10, "INTEGER");
        HashMap map11 = new HashMap();
        this.f17374iILLL1 = map11;
        map11.put(propertyType, TypedValues.Custom.S_BOOLEAN);
        this.f17374iILLL1.put(propertyType2, "byte");
        this.f17374iILLL1.put(propertyType3, "short");
        this.f17374iILLL1.put(propertyType4, m.w);
        this.f17374iILLL1.put(propertyType5, "long");
        this.f17374iILLL1.put(propertyType6, TypedValues.Custom.S_FLOAT);
        this.f17374iILLL1.put(propertyType7, "double");
        this.f17374iILLL1.put(propertyType8, "String");
        this.f17374iILLL1.put(propertyType9, "byte[]");
        this.f17374iILLL1.put(propertyType10, "java.util.Date");
        HashMap map12 = new HashMap();
        this.f17371IiL = map12;
        map12.put(propertyType, "Boolean");
        this.f17371IiL.put(propertyType2, "Byte");
        this.f17371IiL.put(propertyType3, "Short");
        this.f17371IiL.put(propertyType4, "Integer");
        this.f17371IiL.put(propertyType5, "Long");
        this.f17371IiL.put(propertyType6, "Float");
        this.f17371IiL.put(propertyType7, "Double");
        this.f17371IiL.put(propertyType8, "String");
        this.f17371IiL.put(propertyType9, "byte[]");
        this.f17371IiL.put(propertyType10, "java.util.Date");
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public String m13512ILl(PropertyType propertyType) {
        return m13519llL1ii(this.f17375lLi1LL, propertyType);
    }

    public String Ilil() {
        return this.f17370IL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m13513IL() {
        return this.f31530I1I;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int m13514IiL() {
        return this.f31531IL1Iii;
    }

    public String Lil(PropertyType propertyType) {
        return m13519llL1ii(this.f17374iILLL1, propertyType);
    }

    public String LlLI1(PropertyType propertyType) {
        return m13519llL1ii(this.f17371IiL, propertyType);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m13515Ll1() {
        return this.f17373L11I;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m13516L11I() {
        if (this.f31530I1I == null) {
            this.f31530I1I = this.f31533ILil;
        }
        if (this.f17370IL == null) {
            this.f17370IL = this.f31530I1I;
        }
        Iterator it = this.f31534Ilil.iterator();
        while (it.hasNext()) {
            ((LL1IL) it.next()).m13488lIII();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m13517iILLL1() {
        return this.f17372Ll1;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m13518lIiI() {
        return this.f17376il;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public List m13520lLi1LL() {
        return this.f31534Ilil;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m13521il() {
        Iterator it = this.f31534Ilil.iterator();
        while (it.hasNext()) {
            ((LL1IL) it.next()).m13498LLlI1();
        }
    }

    public llI(String str, int i, String str2) {
        String strIL1Iii;
        this.f31532ILL = str;
        if (str.equals("default")) {
            strIL1Iii = "";
        } else {
            strIL1Iii = AbstractC3677lIII.IL1Iii(str);
        }
        this.f17372Ll1 = strIL1Iii;
        this.f31531IL1Iii = i;
        this.f31533ILil = str2;
        this.f31534Ilil = new ArrayList();
        ILL();
    }

    public LL1IL ILil(String str) {
        LL1IL ll1ilIL1Iii = IL1Iii(str);
        ll1ilIL1Iii.m13483iI1iI();
        return ll1ilIL1Iii;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final String m13519llL1ii(Map map, PropertyType propertyType) {
        String str = (String) map.get(propertyType);
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("No mapping for " + propertyType);
    }
}
