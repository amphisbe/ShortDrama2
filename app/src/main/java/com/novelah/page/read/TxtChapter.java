package com.novelah.page.read;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class TxtChapter {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f28036IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f28037ILil;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f9345L11I;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f28035I1I = "";

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List f9343IL = new ArrayList();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public List f28038Ilil = new ArrayList();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public List f9347lLi1LL = new ArrayList();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public List f9346iILLL1 = new ArrayList();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Status f9344IiL = Status.LOADING;

    public enum Status {
        LOADING,
        FINISH,
        ERROR,
        EMPTY,
        CATEGORY_EMPTY,
        CHANGE_SOURCE
    }

    public void I1I(String str) {
        this.f9346iILLL1.add(str);
    }

    public void IL1Iii(li1Ii1i li1ii1i) {
        this.f9343IL.add(li1ii1i);
    }

    public void ILL(int i) {
        this.f9345L11I = i;
    }

    public void ILil(int i) {
        this.f9347lLi1LL.add(Integer.valueOf(i));
    }

    public int Ilil() {
        return this.f9345L11I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m7955IL(int i) {
        this.f28038Ilil.add(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public List m7956IiL() {
        return this.f9347lLi1LL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public List m7957L11I() {
        return this.f28038Ilil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m7958iILLL1() {
        List list = this.f9343IL;
        int i = 0;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((li1Ii1i) it.next()).f9642LlIl == 0) {
                    i++;
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public li1Ii1i m7959lLi1LL() {
        List list = this.f9343IL;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (li1Ii1i) this.f9343IL.get(r0.size() - 1);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List m7960il() {
        return this.f9343IL;
    }

    public TxtChapter(int i) {
        this.f28036IL1Iii = i;
    }
}
