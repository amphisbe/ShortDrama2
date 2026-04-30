package p172ll1lLI;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import p172ll1lLI.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Function f31624IL1Iii;

    public static class IL1Iii implements Comparable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f17451ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final String f17452;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compareTo(IL1Iii iL1Iii) {
            return this.f17452.compareTo(iL1Iii.f17452);
        }

        public IL1Iii(Object obj, String str) {
            this.f17451ill = obj;
            this.f17452 = str;
        }
    }

    public Lil(Function function) {
        this.f31624IL1Iii = function;
    }

    public List ILil(Collection collection) {
        final ArrayList arrayList = new ArrayList(collection.size());
        collection.forEach(new Consumer() { // from class: ll丨1lL丨I.IL丨丨l
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                arrayList.add(new Lil.IL1Iii(obj, (String) this.f17438ill.f31624IL1Iii.apply(obj)));
            }
        });
        Collections.sort(arrayList);
        return arrayList;
    }
}
