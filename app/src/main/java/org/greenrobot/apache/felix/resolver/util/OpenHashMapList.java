package org.greenrobot.apache.felix.resolver.util;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class OpenHashMapList extends OpenHashMap<Object, Object> {
    private static final long serialVersionUID = 0;

    public OpenHashMapList() {
    }

    public OpenHashMapList(int i) {
        super(i);
    }

    public OpenHashMapList deepClone() {
        OpenHashMapList openHashMapList = (OpenHashMapList) super.clone();
        Object[] objArr = openHashMapList.value;
        int length = objArr.length;
        while (true) {
            int i = length - 1;
            if (length <= 0) {
                return openHashMapList;
            }
            Object obj = objArr[i];
            if (obj == null) {
                length = i;
            } else {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(obj);
                throw null;
            }
        }
    }
}
