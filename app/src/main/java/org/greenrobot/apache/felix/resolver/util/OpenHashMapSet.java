package org.greenrobot.apache.felix.resolver.util;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class OpenHashMapSet<K, V> extends OpenHashMap<K, IL1Iii> {
    private static final long serialVersionUID = 1;

    public OpenHashMapSet() {
    }

    public OpenHashMapSet(int i) {
        super(i);
    }

    @Override // org.greenrobot.apache.felix.resolver.util.OpenHashMap
    public IL1Iii compute(K k) {
        return new IL1Iii();
    }

    public OpenHashMapSet<K, V> deepClone() {
        OpenHashMapSet<K, V> openHashMapSet = (OpenHashMapSet) super.clone();
        Object[] objArr = openHashMapSet.value;
        int length = objArr.length;
        while (true) {
            int i = length - 1;
            if (length <= 0) {
                return openHashMapSet;
            }
            Object obj = objArr[i];
            if (obj != null) {
                objArr[i] = new IL1Iii((IL1Iii) obj);
            }
            length = i;
        }
    }
}
