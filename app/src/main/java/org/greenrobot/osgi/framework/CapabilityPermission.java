package org.greenrobot.osgi.framework;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.BasicPermission;
import java.security.Permission;
import java.security.PermissionCollection;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class CapabilityPermission extends BasicPermission {
    private static final int ACTION_ALL = 3;
    static final int ACTION_NONE = 0;
    private static final int ACTION_PROVIDE = 2;
    private static final int ACTION_REQUIRE = 1;
    public static final String PROVIDE = "provide";
    public static final String REQUIRE = "require";
    static final long serialVersionUID = -7662148639076511574L;
    transient int action_mask;
    private volatile String actions;
    final transient Map<String, Object> attributes;
    final transient I1I bundle;
    transient IiL filter;
    private volatile transient Map<String, Object> properties;

    public CapabilityPermission(String str, String str2) {
        this(str, parseActions(str2));
        if (this.filter != null && (this.action_mask & 3) != 1) {
            throw new IllegalArgumentException("invalid action string for filter expression");
        }
    }

    private synchronized void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        setTransients(getName(), parseActions(this.actions));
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
        Map<String, Object> map;
        Map<String, Object> map2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CapabilityPermission)) {
            return false;
        }
        CapabilityPermission capabilityPermission = (CapabilityPermission) obj;
        return this.action_mask == capabilityPermission.action_mask && getName().equals(capabilityPermission.getName()) && ((map = this.attributes) == (map2 = capabilityPermission.attributes) || (map != null && map.equals(map2)));
    }

    private Map<String, Object> getProperties() {
        Map<String, Object> map = this.properties;
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap(5);
        map2.put("capability.namespace", getName());
        this.properties = map2;
        return map2;
    }

    private static int parseActions(String str) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        int i;
        char c8;
        char c9;
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        if (str != null) {
            char[] charArray = str.toCharArray();
            int length = charArray.length - 1;
            if (length >= 0) {
                boolean z = false;
                int i2 = 0;
                while (length != -1) {
                    while (length != -1 && ((c15 = charArray[length]) == ' ' || c15 == '\r' || c15 == '\n' || c15 == '\f' || c15 == '\t')) {
                        length--;
                    }
                    if (length >= 6 && (((c8 = charArray[length - 6]) == 'r' || c8 == 'R') && (((c9 = charArray[length - 5]) == 'e' || c9 == 'E') && (((c10 = charArray[length - 4]) == 'q' || c10 == 'Q') && (((c11 = charArray[length - 3]) == 'u' || c11 == 'U') && (((c12 = charArray[length - 2]) == 'i' || c12 == 'I') && (((c13 = charArray[length - 1]) == 'r' || c13 == 'R') && ((c14 = charArray[length]) == 'e' || c14 == 'E')))))))) {
                        i = i2 | 1;
                    } else {
                        if (length < 6 || !(((c = charArray[length - 6]) == 'p' || c == 'P') && (((c2 = charArray[length - 5]) == 'r' || c2 == 'R') && (((c3 = charArray[length - 4]) == 'o' || c3 == 'O') && (((c4 = charArray[length - 3]) == 'v' || c4 == 'V') && (((c5 = charArray[length - 2]) == 'i' || c5 == 'I') && (((c6 = charArray[length - 1]) == 'd' || c6 == 'D') && ((c7 = charArray[length]) == 'e' || c7 == 'E')))))))) {
                            throw new IllegalArgumentException("invalid permission: " + str);
                        }
                        i = i2 | 2;
                    }
                    i2 = i;
                    boolean z2 = false;
                    while (length >= 7 && !z2) {
                        char c16 = charArray[length - 7];
                        if (c16 != '\t' && c16 != '\n') {
                            if (c16 != '\f') {
                                if (c16 != '\r' && c16 != ' ') {
                                    if (c16 != ',') {
                                        throw new IllegalArgumentException("invalid permission: " + str);
                                    }
                                    z2 = true;
                                }
                            }
                            length--;
                        }
                        length--;
                    }
                    length -= 7;
                    z = z2;
                }
                if (!z) {
                    return i2;
                }
                throw new IllegalArgumentException("invalid permission: " + str);
            }
        }
        return 0;
    }

    private void setTransients(String str, int i) {
        if (i == 0 || (i & 3) != i) {
            throw new IllegalArgumentException("invalid action string");
        }
        this.action_mask = i;
        this.filter = parseFilter(str);
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public String getActions() {
        String str = this.actions;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        int i = this.action_mask;
        boolean z = true;
        if ((i & 1) == 1) {
            sb.append("require");
        } else {
            z = false;
        }
        if ((i & 2) == 2) {
            if (z) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
            sb.append("provide");
        }
        String string = sb.toString();
        this.actions = string;
        return string;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public boolean implies(Permission permission) {
        if (!(permission instanceof CapabilityPermission)) {
            return false;
        }
        CapabilityPermission capabilityPermission = (CapabilityPermission) permission;
        if (capabilityPermission.filter != null) {
            return false;
        }
        return implies0(capabilityPermission, 0);
    }

    public boolean implies0(CapabilityPermission capabilityPermission, int i) {
        int i2 = i | this.action_mask;
        int i3 = capabilityPermission.action_mask;
        if ((i2 & i3) != i3) {
            return false;
        }
        IiL iiL = this.filter;
        return iiL == null ? super.implies(capabilityPermission) : iiL.IL1Iii(capabilityPermission.getProperties());
    }

    @Override // java.security.Permission
    public PermissionCollection newPermissionCollection() {
        return new iILLL1();
    }

    private static IiL parseFilter(String str) {
        String strTrim = str.trim();
        if (strTrim.charAt(0) != '(') {
            return null;
        }
        try {
            return L11I.IL1Iii(strTrim);
        } catch (InvalidSyntaxException e) {
            throw new IllegalArgumentException("invalid filter", e);
        }
    }

    public int hashCode() {
        int iHashCode = ((getName().hashCode() + 527) * 31) + getActions().hashCode();
        Map<String, Object> map = this.attributes;
        if (map != null) {
            return (iHashCode * 31) + map.hashCode();
        }
        return iHashCode;
    }

    public CapabilityPermission(String str, Map<String, ?> map, I1I i1i, String str2) {
        super(str);
        this.actions = null;
        setTransients(str, parseActions(str2));
        if (map == null) {
            throw new IllegalArgumentException("attributes must not be null");
        }
        if (i1i != null) {
            this.attributes = new HashMap(map);
            if ((this.action_mask & 3) != 1) {
                throw new IllegalArgumentException("invalid action string");
            }
            return;
        }
        throw new IllegalArgumentException("bundle must not be null");
    }

    public CapabilityPermission(String str, int i) {
        super(str);
        this.actions = null;
        setTransients(str, i);
        this.attributes = null;
    }
}
