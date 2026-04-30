package com.novelah.page.read;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.novelah.net.response.AnswerItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.novelah.page.read.丨li1Ii1i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class li1Ii1i implements Comparable, MultiItemEntity {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public List f28140I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f9636I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f9637IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public List f9638ILLIi;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public List f28141L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f9641LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public Object f28142LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f9642LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f28143i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public String f28144iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f9644iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public String f28145iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f9645iILilI;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f9647ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f9648ill;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public List f28147lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f9649lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public List f9650li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public List f9651i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f9652;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f9640L11 = -1;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean f9643LlLiLL = true;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public String f9639I = "";

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public String f9646iiIIi11 = "";

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public List f28146l1Lll = new ArrayList();

    public static li1Ii1i I1I(int i, int i2, String str, String str2) {
        li1Ii1i li1ii1i = new li1Ii1i();
        li1ii1i.f9642LlIl = 6;
        li1ii1i.f9644iI1iI = i;
        li1ii1i.f9640L11 = i;
        li1ii1i.f9636I1L11L = i2;
        li1ii1i.f9648ill = i2;
        li1ii1i.f9652 = str;
        li1ii1i.f28144iI = str2;
        return li1ii1i;
    }

    public static li1Ii1i ILil(Object obj, int i, int i2, String str) {
        li1Ii1i li1ii1i = new li1Ii1i();
        li1ii1i.f9642LlIl = 2;
        li1ii1i.f28142LLL = obj;
        li1ii1i.f9644iI1iI = i;
        li1ii1i.f9640L11 = i;
        li1ii1i.f9636I1L11L = i2;
        li1ii1i.f9648ill = i2;
        li1ii1i.f9652 = str;
        return li1ii1i;
    }

    public static li1Ii1i Ilil(int i, int i2, String str) {
        li1Ii1i li1ii1i = new li1Ii1i();
        li1ii1i.f9642LlIl = 5;
        li1ii1i.f9644iI1iI = i;
        li1ii1i.f9640L11 = i;
        li1ii1i.f9636I1L11L = i2;
        li1ii1i.f9648ill = i2;
        li1ii1i.f9652 = str;
        return li1ii1i;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static li1Ii1i m8093IL(int i, int i2, String str, String str2, List list) {
        li1Ii1i li1ii1i = new li1Ii1i();
        li1ii1i.f9642LlIl = 3;
        li1ii1i.f9644iI1iI = i;
        li1ii1i.f9640L11 = i;
        li1ii1i.f9636I1L11L = i2;
        li1ii1i.f9648ill = i2;
        li1ii1i.f9652 = str;
        li1ii1i.f9638ILLIi = list;
        li1ii1i.f28145iIilII1 = str2;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AnswerItem) it.next()).click = true;
        }
        return li1ii1i;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static li1Ii1i m8094IiL(Object obj, int i, int i2, String str) {
        li1Ii1i li1ii1i = new li1Ii1i();
        li1ii1i.f9642LlIl = 7;
        li1ii1i.f28142LLL = obj;
        li1ii1i.f9644iI1iI = i;
        li1ii1i.f9640L11 = i;
        li1ii1i.f9636I1L11L = i2;
        li1ii1i.f9648ill = i2;
        li1ii1i.f9652 = str;
        return li1ii1i;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static li1Ii1i m8095iILLL1() {
        li1Ii1i li1ii1i = new li1Ii1i();
        li1ii1i.f9642LlIl = 1;
        return li1ii1i;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static li1Ii1i m8096lLi1LL(int i, int i2, String str, int i3, String str2, int i4) {
        li1Ii1i li1ii1i = new li1Ii1i();
        li1ii1i.f9642LlIl = 4;
        li1ii1i.f9644iI1iI = i;
        li1ii1i.f9640L11 = i;
        li1ii1i.f9636I1L11L = i2;
        li1ii1i.f9648ill = i2;
        li1ii1i.f9652 = str;
        li1ii1i.f9647ili11 = i3;
        li1ii1i.f28143i1 = str2;
        li1ii1i.f9641LIl = i4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AnswerItem(1));
        arrayList.add(new AnswerItem(2));
        arrayList.add(new AnswerItem(3));
        arrayList.add(new AnswerItem(4));
        arrayList.add(new AnswerItem(5));
        li1ii1i.f9650li11 = arrayList;
        return li1ii1i;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public int compareTo(li1Ii1i li1ii1i) {
        int i = li1ii1i.f9640L11;
        int i2 = this.f9640L11;
        if (i > i2) {
            return -1;
        }
        if (i == i2) {
            return this.f9648ill - li1ii1i.f9648ill;
        }
        return 1;
    }

    public String ILL() {
        return this.f9639I;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public List m8097ILl() {
        return this.f9651i11i;
    }

    public List Lil() {
        return this.f28141L1iI1;
    }

    public boolean LlLI1() {
        List list = this.f28147lL;
        if (list != null && list.size() != 0) {
            Iterator it = this.f28147lL.iterator();
            if (it.hasNext() && ((Integer) it.next()).intValue() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public String m8098Ll1() {
        return this.f9646iiIIi11;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String m8099L11I() {
        StringBuilder sb = new StringBuilder();
        if (this.f28140I1 != null) {
            for (int i = 0; i < this.f28140I1.size(); i++) {
                sb.append((String) this.f28140I1.get(i));
            }
        }
        return sb.toString();
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.f9642LlIl;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public String m8100lIiI(int i) {
        return (String) this.f28140I1.get(i);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List m8101il() {
        return this.f28147lL;
    }
}
