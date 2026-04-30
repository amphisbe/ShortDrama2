package p180ll;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public enum IL1Iii {
    MARKUP("@@markup"),
    NESTED_MARKUP("@@nested_markup"),
    ATTRIBUTES_MARKUP("@@attributes_markup"),
    TEXT("@@text"),
    START_TAG("@@start_tag"),
    END_TAG("@@end_tag"),
    QNAME("@@qname"),
    NAMESPACE("@@namespace"),
    LOCAL_NAME("@@local_name"),
    ATTRIBUTES("@@"),
    PREVIOUS_SIBLING_ELEMENT("@@previous_sibling_element"),
    NEXT_SIBLING_ELEMENT("@@next_sibling_element");


    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f17736ill;

    public String getKey() {
        return this.f17736ill;
    }

    IL1Iii(String str) {
        this.f17736ill = str;
    }

    public static boolean containsKey(String str) {
        for (IL1Iii iL1Iii : values()) {
            if (iL1Iii.getKey().equals(str)) {
                return true;
            }
        }
        return false;
    }
}
