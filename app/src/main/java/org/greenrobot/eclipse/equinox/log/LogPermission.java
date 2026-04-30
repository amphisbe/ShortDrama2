package org.greenrobot.eclipse.equinox.log;

import java.security.Permission;
import java.security.PermissionCollection;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LogPermission extends Permission {
    private static final String ALL = "*";
    public static final String LOG = "log";
    private static final long serialVersionUID = -441193976837153362L;

    public boolean equals(Object obj) {
        return obj instanceof LogPermission;
    }

    @Override // java.security.Permission
    public String getActions() {
        return "log";
    }

    public int hashCode() {
        return LogPermission.class.hashCode();
    }

    @Override // java.security.Permission
    public boolean implies(Permission permission) {
        return permission instanceof LogPermission;
    }

    @Override // java.security.Permission
    public PermissionCollection newPermissionCollection() {
        return new LogPermissionCollection();
    }

    public LogPermission(String str, String str2) {
        super(str);
        if (str.equals("*")) {
            String strTrim = str2.trim();
            if (!strTrim.equalsIgnoreCase("log") && !strTrim.equals("*")) {
                throw new IllegalArgumentException("actions must be * or log");
            }
            return;
        }
        throw new IllegalArgumentException("name must be *");
    }
}
