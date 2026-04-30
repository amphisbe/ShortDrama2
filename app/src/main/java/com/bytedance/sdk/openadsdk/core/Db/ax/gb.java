package com.bytedance.sdk.openadsdk.core.Db.ax;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.Czi;
import com.bytedance.sdk.component.utils.OR;
import com.bytedance.sdk.component.utils.jK;
import com.bytedance.sdk.openadsdk.CJb.gb.gq;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.b0.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb {
    private static volatile gb gb;
    private String pFY;
    private final Map<bwT, pFY> ax = new ConcurrentHashMap();
    private final Map<String, JSONObject> gq = new ConcurrentHashMap();
    private final AtomicBoolean jK = new AtomicBoolean(false);
    private final Set<String> cHk = Collections.synchronizedSet(new HashSet());
    private final ConcurrentHashMap<String, com.bytedance.sdk.component.Czi.pFY.gb> Czi = new ConcurrentHashMap<>();
    private final Map<String, String> Ofk = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Db.ax.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0246gb {
        void gb(boolean z);
    }

    public static class pFY {
        long ax;
        long gb;
        long gq;
        long pFY;

        private pFY() {
        }

        public long gb() {
            return this.pFY - this.gb;
        }

        public long pFY() {
            return this.gq - this.ax;
        }

        public pFY ax(long j) {
            this.ax = j;
            return this;
        }

        public pFY gb(long j) {
            this.gb = j;
            return this;
        }

        public pFY gq(long j) {
            this.gq = j;
            return this;
        }

        public pFY pFY(long j) {
            this.pFY = j;
            return this;
        }
    }

    public static void ax(File file) {
        try {
            if (!file.exists() || file.setLastModified(System.currentTimeMillis())) {
                return;
            }
            file.renameTo(file);
            file.lastModified();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File gq(File file) {
        File file2 = new File(file, "tt_open_ad_sdk_check_res.dat");
        return jK(file2) ? file2 : new File(file, "tt_open_ad_sdk_check_res.dat");
    }

    private boolean jK(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead();
    }

    public void pFY() {
        if (this.jK.get()) {
            return;
        }
        UF.gb(new Ofk("PlayableCache_init") { // from class: com.bytedance.sdk.openadsdk.core.Db.ax.gb.1
            @Override // java.lang.Runnable
            public void run() {
                File[] fileArrListFiles;
                try {
                    String strGq = gb.this.gq();
                    if (!TextUtils.isEmpty(strGq)) {
                        File file = new File(strGq);
                        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                            for (File file2 : fileArrListFiles) {
                                if (file2 != null) {
                                    try {
                                        File fileGb = gb.gb(file2);
                                        if (fileGb != null && fileGb.exists()) {
                                            gb.this.Ofk.put(file2.getName(), fileGb.getAbsolutePath());
                                        }
                                        gb.this.gb(gb.this.gq(fileGb), true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                com.bytedance.sdk.openadsdk.CJb.gb.ax.gb().gb(gb.this.Ofk);
                gb.this.jK.set(true);
            }
        });
    }

    private gb() {
    }

    private String jK() {
        if (TextUtils.isEmpty(this.pFY)) {
            try {
                File file = new File(ZMn.gb().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.pFY = file.getAbsolutePath();
            } catch (Throwable th) {
                CJb.ax("PlayableCache", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.pFY;
    }

    public static void pFY(File file) {
        ax(file);
        try {
            id.pFY().kf().gb(file);
        } catch (Throwable unused) {
        }
    }

    public static gb gb() {
        if (gb == null) {
            synchronized (gb.class) {
                try {
                    if (gb == null) {
                        gb = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String gq() {
        File file = new File(jK(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public void pFY(bwT bwt) {
        if (bwt == null || bwt.hZZ() == null || TextUtils.isEmpty(bwt.hZZ().Db()) || !com.bytedance.sdk.openadsdk.eo.gb.gb("can_cancel_playable", false)) {
            return;
        }
        com.bytedance.sdk.component.Czi.pFY.gb gbVar = this.Czi.get(bwt.hZZ().Db());
        if (gbVar != null) {
            gbVar.pFY();
        }
    }

    public Map<String, String> ax() {
        return this.Ofk;
    }

    public boolean gb(bwT bwt) {
        if (this.jK.get() && bwt != null && bwt.hZZ() != null && bwt.hZZ().Db() != null) {
            try {
                if (!TextUtils.isEmpty(this.Ofk.get(jK.gb(bwt.hZZ().Db())))) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject gb(File file, boolean z) {
        byte[] bArrGq;
        String strPFY;
        try {
            if (!jK(file) || (bArrGq = Czi.gq(file)) == null || bArrGq.length <= 0) {
                return null;
            }
            if (TextUtils.equals(file.getName(), "tt_open_ad_sdk_check_res.dat")) {
                strPFY = com.bytedance.sdk.component.utils.gb.ax(new String(bArrGq));
            } else {
                strPFY = com.bytedance.sdk.component.gq.gb.pFY(new String(bArrGq), com.bytedance.sdk.openadsdk.core.gb.pFY());
            }
            if (TextUtils.isEmpty(strPFY)) {
                return null;
            }
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strPFY);
            if (z && jSONObjectJsonObjectInit.length() > 0) {
                this.gq.put(file.getParentFile().getName(), jSONObjectJsonObjectInit);
            }
            return jSONObjectJsonObjectInit;
        } catch (Throwable unused) {
            return null;
        }
    }

    public WebResourceResponse gb(String str, String str2, String str3) {
        String mimeTypeFromExtension;
        File fileGb;
        try {
            WebResourceResponse webResourceResponseGb = com.bytedance.sdk.openadsdk.CJb.gb.ax.gb().gb(str3);
            if (webResourceResponseGb != null) {
                return webResourceResponseGb;
            }
            if (this.jK.get() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                try {
                    if ((str3.startsWith(d.v) || str3.startsWith(d.u)) && str3.contains("?")) {
                        str3 = str3.split("\\?")[0];
                        if (str3.endsWith("/")) {
                            str3 = str3.substring(0, str3.length() - 1);
                        }
                    }
                    mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str3));
                } catch (Throwable unused) {
                    mimeTypeFromExtension = null;
                }
                if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                    return null;
                }
                String strGb = jK.gb(str);
                if (TextUtils.isEmpty(strGb)) {
                    return null;
                }
                String str4 = this.Ofk.get(strGb);
                if (!TextUtils.isEmpty(str4)) {
                    fileGb = new File(str4);
                } else {
                    fileGb = gb(new File(gq(), strGb));
                    if (fileGb != null && fileGb.exists()) {
                        this.Ofk.put(strGb, fileGb.getAbsolutePath());
                    }
                }
                if (fileGb != null && fileGb.exists()) {
                    String strGb2 = gb(str2);
                    if (TextUtils.isEmpty(strGb2)) {
                        return null;
                    }
                    String strReplace = str3.replace(strGb2, "");
                    if (!TextUtils.isEmpty(strReplace) && !strReplace.startsWith(d.u) && !strReplace.startsWith(d.v)) {
                        File file = new File(fileGb, strReplace);
                        if (file.exists() && gb(strGb, strReplace, file) && file.getCanonicalPath().startsWith(fileGb.getCanonicalPath())) {
                            return new WebResourceResponse(mimeTypeFromExtension, a.R1, new FileInputStream(file));
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            CJb.gb("PlayableCache", "playable intercept error: ", th);
        }
        return null;
    }

    public static File gb(File file) {
        File[] fileArrListFiles;
        if (file != null && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2 != null && file2.isFile() && "index.html".equals(file2.getName())) {
                    return file;
                }
            }
            for (File file3 : fileArrListFiles) {
                if (file3 != null && file3.isDirectory()) {
                    return gb(file3);
                }
            }
        }
        return null;
    }

    private String gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit != null && strArrSplit.length == 2) {
            String str2 = strArrSplit[0];
            if (str2 != null && str2.endsWith("/")) {
                str = str.substring(0, strArrSplit.length - 1);
            }
            String str3 = strArrSplit[0];
            if (str3 != null && str3.endsWith("index.html")) {
                str = strArrSplit[0];
            }
        }
        return str.replace("index.html", "");
    }

    private boolean gb(String str, String str2, File file) {
        if (file != null && file.exists()) {
            JSONObject jSONObject = this.gq.get(str);
            if (jSONObject == null) {
                return true;
            }
            String strOptString = jSONObject.optString(str2);
            if (strOptString != null && strOptString.equalsIgnoreCase(jK.gb(file))) {
                return true;
            }
        }
        return false;
    }

    public void gb(final bwT bwt, final InterfaceC0246gb interfaceC0246gb) {
        File file;
        if (gq.gb().pFY() && bwt != null && ixo.cHk(bwt) && bwt.MIe() != null && !TextUtils.isEmpty(bwt.MIe().getBidAdm())) {
            com.bytedance.sdk.openadsdk.core.Db.ax.pFY.gb(bwt, -705, "server bidding pre render");
            gb(interfaceC0246gb, false);
            return;
        }
        if (bwt != null && bwt.hZZ() != null && !TextUtils.isEmpty(bwt.hZZ().Db())) {
            final String strDb = bwt.hZZ().Db();
            if (this.cHk.contains(strDb)) {
                return;
            }
            this.ax.put(bwt, new pFY().gb(System.currentTimeMillis()));
            com.bytedance.sdk.openadsdk.core.Db.ax.pFY.gb(bwt);
            String strGb = jK.gb(strDb);
            final File file2 = new File(gq(), strGb);
            String str = this.Ofk.get(strGb);
            if (TextUtils.isEmpty(str)) {
                file = gb(file2);
                if (file != null && file.exists()) {
                    this.Ofk.put(strGb, file.getAbsolutePath());
                }
            } else {
                file = new File(str);
            }
            if (file != null && file.exists()) {
                com.bytedance.sdk.openadsdk.core.Db.ax.pFY.gb(bwt, -702, (String) null);
                ax(file2);
                this.ax.remove(bwt);
                gb(interfaceC0246gb, true);
                return;
            }
            try {
                Czi.ax(file2);
            } catch (Throwable unused) {
            }
            this.cHk.add(strDb);
            File file3 = new File(jK(), strGb + ".zip");
            com.bytedance.sdk.component.Czi.pFY.gb gbVarGq = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().gq();
            this.Czi.put(strDb, gbVarGq);
            gbVarGq.pFY(strDb);
            gbVarGq.gb(file3.getParent(), file3.getName());
            gbVarGq.gb(7);
            gbVarGq.gb("playable_download");
            gbVarGq.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.Db.ax.gb.2
                @Override // com.bytedance.sdk.component.Czi.gb.gb
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, final com.bytedance.sdk.component.Czi.pFY pfy) {
                    gb.this.cHk.remove(strDb);
                    gb.this.Czi.remove(strDb);
                    final pFY pfy2 = (pFY) gb.this.ax.remove(bwt);
                    if (pfy2 != null) {
                        pfy2.pFY(System.currentTimeMillis());
                    }
                    if (pfy.cHk() && pfy.jK() != null && pfy.jK().exists()) {
                        UF.pFY(new Ofk("downloadZip") { // from class: com.bytedance.sdk.openadsdk.core.Db.ax.gb.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                boolean z;
                                long jGb;
                                long jPFY;
                                try {
                                    pFY pfy3 = pfy2;
                                    if (pfy3 != null) {
                                        pfy3.ax(System.currentTimeMillis());
                                    }
                                    OR.gb(pfy.jK().getAbsolutePath(), file2.getAbsolutePath());
                                    pFY pfy4 = pfy2;
                                    if (pfy4 != null) {
                                        pfy4.gq(System.currentTimeMillis());
                                    }
                                    pFY pfy5 = pfy2;
                                    if (pfy5 != null) {
                                        jGb = pfy5.gb();
                                        jPFY = pfy2.pFY();
                                    } else {
                                        jGb = 0;
                                        jPFY = 0;
                                    }
                                    com.bytedance.sdk.openadsdk.core.Db.ax.pFY.gb(bwt, jGb, jPFY);
                                    gb.pFY(file2);
                                    z = true;
                                    try {
                                        File fileGb = gb.gb(file2);
                                        if (fileGb != null && fileGb.exists()) {
                                            gb.this.Ofk.put(file2.getName(), fileGb.getAbsolutePath());
                                        }
                                        gb.this.gb(gb.this.gq(fileGb), true);
                                    } catch (Throwable unused2) {
                                    }
                                } catch (Throwable th) {
                                    CJb.gb("PlayableCache", "unzip error: ", th);
                                    com.bytedance.sdk.openadsdk.core.Db.ax.pFY.gb(bwt, -704, th.getMessage());
                                    z = false;
                                }
                                try {
                                    pfy.jK().delete();
                                } catch (Throwable unused3) {
                                }
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                gb.this.gb(interfaceC0246gb, z);
                            }
                        });
                    } else {
                        com.bytedance.sdk.openadsdk.core.Db.ax.pFY.gb(bwt, pfy.gb() != 0 ? pfy.gb() : -700, (String) null);
                        gb.this.gb(interfaceC0246gb, false);
                    }
                }

                @Override // com.bytedance.sdk.component.Czi.gb.gb
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
                    gb.this.cHk.remove(strDb);
                    gb.this.Czi.remove(strDb);
                    gb.this.ax.remove(bwt);
                    com.bytedance.sdk.openadsdk.core.Db.ax.pFY.gb(bwt, -700, iOException.getMessage());
                    gb.this.gb(interfaceC0246gb, false);
                }
            });
            return;
        }
        com.bytedance.sdk.openadsdk.core.Db.ax.pFY.gb(bwt, -701, (String) null);
        gb(interfaceC0246gb, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final InterfaceC0246gb interfaceC0246gb, final boolean z) {
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.ax.gb.3
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC0246gb interfaceC0246gb2 = interfaceC0246gb;
                if (interfaceC0246gb2 != null) {
                    interfaceC0246gb2.gb(z);
                }
            }
        });
    }
}
