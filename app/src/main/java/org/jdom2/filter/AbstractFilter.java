package org.jdom2.filter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import org.jdom2.Content;
import p208IiLL.I1I;
import p208IiLL.IL1Iii;
import p208IiLL.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class AbstractFilter<T> implements Filter<T> {
    private static final long serialVersionUID = 200;

    @Override // org.jdom2.filter.Filter
    public final Filter<T> and(Filter<?> filter) {
        return new IL1Iii(filter, this);
    }

    @Override // org.jdom2.filter.Filter
    public List<T> filter(List<?> list) {
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        if (!(list instanceof RandomAccess)) {
            ArrayList arrayList = new ArrayList(10);
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                T tFilter = filter(it.next());
                if (tFilter != null) {
                    arrayList.add(tFilter);
                }
            }
            return arrayList.isEmpty() ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList);
        }
        int size = list.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            T tFilter2 = filter(list.get(i));
            if (tFilter2 != null) {
                arrayList2.add(tFilter2);
            }
        }
        return arrayList2.isEmpty() ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList2);
    }

    @Override // org.jdom2.filter.Filter
    public final Filter<?> negate() {
        return this instanceof ILil ? ((ILil) this).IL1Iii() : new ILil(this);
    }

    @Override // org.jdom2.filter.Filter
    public final Filter<? extends Content> or(Filter<?> filter) {
        return new I1I(this, filter);
    }

    @Override // org.jdom2.filter.Filter
    public <R> Filter<R> refine(Filter<R> filter) {
        return new IL1Iii(this, filter);
    }

    @Override // org.jdom2.filter.Filter
    public final boolean matches(Object obj) {
        if (filter(obj) != null) {
            return true;
        }
        return false;
    }
}
