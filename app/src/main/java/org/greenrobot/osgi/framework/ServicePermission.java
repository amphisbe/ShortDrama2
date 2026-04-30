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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ServicePermission extends BasicPermission {
    private static final int ACTION_ALL = 3;
    private static final int ACTION_GET = 1;
    static final int ACTION_NONE = 0;
    private static final int ACTION_REGISTER = 2;
    public static final String GET = "get";
    public static final String REGISTER = "register";
    static final long serialVersionUID = -7662148639076511574L;
    transient int action_mask;
    private volatile String actions;
    transient IiL filter;
    final transient String[] objectClass;
    private transient String prefix;
    private volatile transient Map<String, Object> properties;
    final transient Ll1 service;
    private transient boolean wildcard;

    public ServicePermission(String str, String str2) {
        this(str, parseActions(str2));
        if (this.filter != null && (this.action_mask & 3) != 1) {
            throw new IllegalArgumentException("invalid action string for filter expression");
        }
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
        if (!(obj instanceof ServicePermission)) {
            return false;
        }
        ServicePermission servicePermission = (ServicePermission) obj;
        return this.action_mask == servicePermission.action_mask && getName().equals(servicePermission.getName());
    }

    private static String createName(Ll1 ll1) {
        if (ll1 == null) {
            throw new IllegalArgumentException("reference must not be null");
        }
        return "(service.id=" + ll1.l1Lll("service.id") + ")";
    }

    private Map<String, Object> getProperties() {
        Map<String, Object> map = this.properties;
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap(1);
        map2.put("objectClass", new String[]{getName()});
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
        char c8;
        int i;
        int i2;
        char c9;
        char c10;
        char c11;
        char c12;
        if (str != null) {
            char[] charArray = str.toCharArray();
            int length = charArray.length - 1;
            if (length >= 0) {
                boolean z = false;
                int i3 = 0;
                while (length != -1) {
                    while (length != -1 && ((c12 = charArray[length]) == ' ' || c12 == '\r' || c12 == '\n' || c12 == '\f' || c12 == '\t')) {
                        length--;
                    }
                    if (length >= 2 && (((c9 = charArray[length - 2]) == 'g' || c9 == 'G') && (((c10 = charArray[length - 1]) == 'e' || c10 == 'E') && ((c11 = charArray[length]) == 't' || c11 == 'T')))) {
                        i = i3 | 1;
                        i2 = 3;
                    } else {
                        if (length < 7 || !(((c = charArray[length - 7]) == 'r' || c == 'R') && (((c2 = charArray[length - 6]) == 'e' || c2 == 'E') && (((c3 = charArray[length - 5]) == 'g' || c3 == 'G') && (((c4 = charArray[length - 4]) == 'i' || c4 == 'I') && (((c5 = charArray[length - 3]) == 's' || c5 == 'S') && (((c6 = charArray[length - 2]) == 't' || c6 == 'T') && (((c7 = charArray[length - 1]) == 'e' || c7 == 'E') && ((c8 = charArray[length]) == 'r' || c8 == 'R'))))))))) {
                            throw new IllegalArgumentException("invalid permission: " + str);
                        }
                        i = i3 | 2;
                        i2 = 8;
                    }
                    i3 = i;
                    boolean z2 = false;
                    while (length >= i2 && !z2) {
                        char c13 = charArray[length - i2];
                        if (c13 != '\t' && c13 != '\n') {
                            if (c13 != '\f') {
                                if (c13 != '\r' && c13 != ' ') {
                                    if (c13 != ',') {
                                        throw new IllegalArgumentException("invalid permission: " + str);
                                    }
                                    z2 = true;
                                }
                            }
                            length--;
                        }
                        length--;
                    }
                    length -= i2;
                    z = z2;
                }
                if (!z) {
                    return i3;
                }
                throw new IllegalArgumentException("invalid permission: " + str);
            }
        }
        return 0;
    }

    private void setTransients(IiL iiL, int i) {
        if (i == 0 || (i & 3) != i) {
            throw new IllegalArgumentException("invalid action string");
        }
        this.action_mask = i;
        this.filter = iiL;
        if (iiL == null) {
            String name = getName();
            int length = name.length();
            int i2 = length - 1;
            boolean z = name.charAt(i2) == '*' && (length == 1 || name.charAt(length + (-2)) == '.');
            this.wildcard = z;
            if (!z || length <= 1) {
                return;
            }
            this.prefix = name.substring(0, i2);
        }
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
            sb.append(GET);
        } else {
            z = false;
        }
        if ((i & 2) == 2) {
            if (z) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
            sb.append(REGISTER);
        }
        String string = sb.toString();
        this.actions = string;
        return string;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public boolean implies(Permission permission) {
        if (!(permission instanceof ServicePermission)) {
            return false;
        }
        ServicePermission servicePermission = (ServicePermission) permission;
        if (servicePermission.filter != null) {
            return false;
        }
        return implies0(servicePermission, 0);
    }

    public boolean implies0(ServicePermission servicePermission, int i) {
        int i2 = i | this.action_mask;
        int i3 = servicePermission.action_mask;
        if ((i2 & i3) != i3) {
            return false;
        }
        boolean z = this.wildcard;
        if (z && this.prefix == null) {
            return true;
        }
        IiL iiL = this.filter;
        if (iiL != null) {
            return iiL.IL1Iii(servicePermission.getProperties());
        }
        String[] strArr = servicePermission.objectClass;
        if (strArr == null) {
            return super.implies(servicePermission);
        }
        if (z) {
            int length = this.prefix.length();
            for (String str : strArr) {
                if (str.length() > length && str.startsWith(this.prefix)) {
                    return true;
                }
            }
        } else {
            String name = getName();
            for (String str2 : strArr) {
                if (str2.equals(name)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.security.Permission
    public PermissionCollection newPermissionCollection() {
        return new ILL();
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
        return ((getName().hashCode() + 527) * 31) + getActions().hashCode();
    }

    public ServicePermission(Ll1 ll1, String str) {
        super(createName(ll1));
        this.actions = null;
        setTransients(null, parseActions(str));
        this.objectClass = (String[]) ll1.l1Lll("objectClass");
        if ((this.action_mask & 3) != 1) {
            throw new IllegalArgumentException("invalid action string");
        }
    }

    public ServicePermission(String str, int i) {
        super(str);
        this.actions = null;
        setTransients(parseFilter(str), i);
        this.objectClass = null;
    }
}
