package org.greenrobot.osgi.framework;

import androidx.webkit.ProxyConfig;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.BasicPermission;
import java.security.Permission;
import java.security.PermissionCollection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class AdaptPermission extends BasicPermission {
    private static final int ACTION_ADAPT = 1;
    private static final int ACTION_ALL = 1;
    static final int ACTION_NONE = 0;
    public static final String ADAPT = "adapt";
    private static final long serialVersionUID = 1;
    transient int action_mask;
    private volatile String actions;
    final transient I1I bundle;
    transient IiL filter;
    private volatile transient Map<String, Object> properties;

    public AdaptPermission(String str, String str2) {
        this(parseFilter(str), parseActions(str2));
    }

    private static int parseActions(String str) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        if (str != null) {
            char[] charArray = str.toCharArray();
            int length = charArray.length - 1;
            if (length >= 0) {
                boolean z = false;
                int i = 0;
                while (length != -1) {
                    while (length != -1 && ((c6 = charArray[length]) == ' ' || c6 == '\r' || c6 == '\n' || c6 == '\f' || c6 == '\t')) {
                        length--;
                    }
                    if (length < 4 || !(((c = charArray[length - 4]) == 'a' || c == 'A') && (((c2 = charArray[length - 3]) == 'd' || c2 == 'D') && (((c3 = charArray[length - 2]) == 'a' || c3 == 'A') && (((c4 = charArray[length - 1]) == 'p' || c4 == 'P') && ((c5 = charArray[length]) == 't' || c5 == 'T')))))) {
                        throw new IllegalArgumentException("invalid actions: " + str);
                    }
                    boolean z2 = false;
                    while (length >= 5 && !z2) {
                        char c7 = charArray[length - 5];
                        if (c7 != '\t' && c7 != '\n' && c7 != '\f' && c7 != '\r' && c7 != ' ') {
                            if (c7 != ',') {
                                throw new IllegalArgumentException("invalid permission: " + str);
                            }
                            z2 = true;
                        }
                        length--;
                    }
                    length -= 5;
                    i = 1;
                    z = z2;
                }
                if (!z) {
                    return i;
                }
                throw new IllegalArgumentException("invalid actions: " + str);
            }
        }
        return 0;
    }

    private synchronized void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        setTransients(parseFilter(getName()), parseActions(this.actions));
    }

    private synchronized void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            if (this.actions == null) {
                getActions();
            }
            objectOutputStream.defaultWriteObject();
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdaptPermission)) {
            return false;
        }
        AdaptPermission adaptPermission = (AdaptPermission) obj;
        return this.action_mask == adaptPermission.action_mask && getName().equals(adaptPermission.getName());
    }

    public AdaptPermission(String str, I1I i1i, String str2) {
        super(str);
        this.actions = null;
        setTransients(null, parseActions(str2));
        if (str == null) {
            throw new NullPointerException("adaptClass must not be null");
        }
        if (i1i == null) {
            throw new NullPointerException("adaptableBundle must not be null");
        }
    }

    private Map<String, Object> getProperties() {
        Map<String, Object> map = this.properties;
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap(5);
        map2.put("adaptClass", getName());
        this.properties = map2;
        return map2;
    }

    private void setTransients(IiL iiL, int i) {
        this.filter = iiL;
        if (i == 0 || (i & 1) != i) {
            throw new IllegalArgumentException("invalid action string");
        }
        this.action_mask = i;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public String getActions() {
        String str = this.actions;
        if (str != null) {
            return str;
        }
        this.actions = ADAPT;
        return ADAPT;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public boolean implies(Permission permission) {
        if (!(permission instanceof AdaptPermission)) {
            return false;
        }
        AdaptPermission adaptPermission = (AdaptPermission) permission;
        if (adaptPermission.filter != null) {
            return false;
        }
        return implies0(adaptPermission, 0);
    }

    public boolean implies0(AdaptPermission adaptPermission, int i) {
        int i2 = i | this.action_mask;
        int i3 = adaptPermission.action_mask;
        if ((i2 & i3) != i3) {
            return false;
        }
        IiL iiL = this.filter;
        if (iiL == null) {
            return true;
        }
        return iiL.IL1Iii(adaptPermission.getProperties());
    }

    @Override // java.security.Permission
    public PermissionCollection newPermissionCollection() {
        return new IL1Iii();
    }

    private static IiL parseFilter(String str) {
        String strTrim = str.trim();
        if (strTrim.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
            return null;
        }
        try {
            return L11I.IL1Iii(strTrim);
        } catch (InvalidSyntaxException e) {
            throw new IllegalArgumentException("invalid filter", e);
        }
    }

    public int hashCode() {
        return ((getName().hashCode() + 527) * 31) + getActions().hashCode();
    }

    public AdaptPermission(IiL iiL, int i) {
        super(iiL == null ? ProxyConfig.MATCH_ALL_SCHEMES : iiL.toString());
        this.actions = null;
        setTransients(iiL, i);
    }
}
