package org.jdom2;

import java.util.Iterator;
import p239iI.ILL;

/* JADX INFO: renamed from: org.jdom2.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class IL implements p212Ii1.IL1Iii {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f32928LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Iterator f19037LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Parent f19038ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Object[] f19040 = new Object[16];

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f19036L11 = 0;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Iterator f19035IIiI = null;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public Iterator f19039lliiI1 = null;

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public IL iterator() {
        return new IL(this.f19038ill);
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public Content next() {
        Iterator it;
        Iterator it2 = this.f19035IIiI;
        if (it2 != null) {
            this.f19037LlIl = it2;
            this.f19035IIiI = null;
        } else {
            Iterator it3 = this.f19039lliiI1;
            if (it3 != null) {
                this.f19037LlIl = it3;
                this.f19039lliiI1 = null;
            }
        }
        Content content = (Content) this.f19037LlIl.next();
        if (content instanceof Element) {
            Element element = (Element) content;
            if (element.getContentSize() > 0) {
                this.f19035IIiI = element.getContent().iterator();
                int i = this.f19036L11;
                Object[] objArr = this.f19040;
                if (i >= objArr.length) {
                    this.f19040 = ILL.ILil(objArr, i + 16);
                }
                Object[] objArr2 = this.f19040;
                int i2 = this.f19036L11;
                this.f19036L11 = i2 + 1;
                objArr2[i2] = this.f19037LlIl;
                return content;
            }
        }
        if (!this.f19037LlIl.hasNext()) {
            do {
                int i3 = this.f19036L11;
                if (i3 <= 0) {
                    this.f19039lliiI1 = null;
                    this.f32928LLL = false;
                    return content;
                }
                Object[] objArr3 = this.f19040;
                int i4 = i3 - 1;
                this.f19036L11 = i4;
                it = (Iterator) objArr3[i4];
                this.f19039lliiI1 = it;
                objArr3[i4] = null;
            } while (!it.hasNext());
        }
        return content;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f32928LLL;
    }

    @Override // java.util.Iterator
    public void remove() {
        Iterator it;
        this.f19037LlIl.remove();
        this.f19035IIiI = null;
        if (this.f19037LlIl.hasNext() || this.f19039lliiI1 != null) {
            return;
        }
        do {
            int i = this.f19036L11;
            if (i <= 0) {
                this.f19039lliiI1 = null;
                this.f32928LLL = false;
                return;
            }
            Object[] objArr = this.f19040;
            int i2 = i - 1;
            this.f19036L11 = i2;
            it = (Iterator) objArr[i2];
            objArr[i2] = null;
            this.f19039lliiI1 = it;
        } while (!it.hasNext());
    }

    public IL(Parent parent) {
        this.f19037LlIl = null;
        this.f32928LLL = true;
        this.f19038ill = parent;
        Iterator<Content> it = parent.getContent().iterator();
        this.f19037LlIl = it;
        this.f32928LLL = it.hasNext();
    }
}
