package org.greenrobot.eclipse.jdt.core;

import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.Map;
import p165lil.lliiI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class iIilII1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final int f32199IL1Iii = 0;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final int f32200ILil = 1;

    public static p186ll.IL1Iii IL1Iii(Map map) {
        return ILil(map, f32199IL1Iii);
    }

    public static p186ll.IL1Iii ILil(Map map, int i) {
        if (map == null) {
            map = I1L11L.ILL();
        }
        HashMap map2 = new HashMap(map);
        if (i == f32199IL1Iii) {
            map2.put("org.greenrobot.eclipse.jdt.core.formatter.format_line_comment_starting_on_first_column", "true");
            map2.put("org.greenrobot.eclipse.jdt.core.formatter.never_indent_block_comments_on_first_column", TJAdUnitConstants.String.FALSE);
            map2.put("org.greenrobot.eclipse.jdt.core.formatter.never_indent_line_comments_on_first_column", TJAdUnitConstants.String.FALSE);
        }
        if (((String) map.get("org.greenrobot.eclipse.jdt.core.javaFormatter")) == null) {
            return new org.greenrobot.eclipse.jdt.internal.formatter.ILil(map2);
        }
        lliiI1.ILil();
        throw null;
    }
}
