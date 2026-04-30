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
public final class PackagePermission extends BasicPermission {
    private static final int ACTION_ALL = 3;
    private static final int ACTION_EXPORT = 1;
    private static final int ACTION_IMPORT = 2;
    static final int ACTION_NONE = 0;
    public static final String EXPORT = "export";
    public static final String EXPORTONLY = "exportonly";
    public static final String IMPORT = "import";
    static final long serialVersionUID = -5107705877071099135L;
    transient int action_mask;
    private volatile String actions;
    final transient I1I bundle;
    transient IiL filter;
    private volatile transient Map<String, Object> properties;

    public PackagePermission(String str, String str2) {
        this(str, parseActions(str2));
        if (this.filter != null && (this.action_mask & 3) != 2) {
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PackagePermission)) {
            return false;
        }
        PackagePermission packagePermission = (PackagePermission) obj;
        return this.action_mask == packagePermission.action_mask && getName().equals(packagePermission.getName());
    }

    private Map<String, Object> getProperties() {
        Map<String, Object> map = this.properties;
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap(5);
        map2.put("package.name", getName());
        this.properties = map2;
        return map2;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:111:0x013f
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    private static int parseActions(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.osgi.framework.PackagePermission.parseActions(java.lang.String):int");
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
            sb.append(EXPORTONLY);
        } else {
            z = false;
        }
        if ((i & 2) == 2) {
            if (z) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
            sb.append(IMPORT);
        }
        String string = sb.toString();
        this.actions = string;
        return string;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public boolean implies(Permission permission) {
        if (!(permission instanceof PackagePermission)) {
            return false;
        }
        PackagePermission packagePermission = (PackagePermission) permission;
        if (packagePermission.filter != null) {
            return false;
        }
        return implies0(packagePermission, 0);
    }

    public boolean implies0(PackagePermission packagePermission, int i) {
        int i2 = i | this.action_mask;
        int i3 = packagePermission.action_mask;
        if ((i2 & i3) != i3) {
            return false;
        }
        IiL iiL = this.filter;
        return iiL == null ? super.implies(packagePermission) : iiL.IL1Iii(packagePermission.getProperties());
    }

    @Override // java.security.Permission
    public PermissionCollection newPermissionCollection() {
        return new C3755il();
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

    public PackagePermission(String str, I1I i1i, String str2) {
        super(str);
        this.actions = null;
        setTransients(str, parseActions(str2));
        if (i1i != null) {
            if (this.filter == null) {
                if ((this.action_mask & 3) != 2) {
                    throw new IllegalArgumentException("invalid action string");
                }
                return;
            }
            throw new IllegalArgumentException("invalid name");
        }
        throw new IllegalArgumentException("bundle must not be null");
    }

    public PackagePermission(String str, int i) {
        super(str);
        this.actions = null;
        setTransients(str, i);
    }
}
