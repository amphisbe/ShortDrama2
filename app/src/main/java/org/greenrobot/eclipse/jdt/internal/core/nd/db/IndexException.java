package org.greenrobot.eclipse.jdt.internal.core.nd.db;

import IL1lIiiI.llliI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.io.IOUtils;
import p165lil.L1l;
import p165lil.li11;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IndexException extends RuntimeException {
    private static final long serialVersionUID = -6561893929558916225L;
    private List<llliI> relatedAddresses;
    private L1l status;
    private long time;

    public IndexException(L1l l1l) {
        this.relatedAddresses = new ArrayList();
        this.time = -1L;
        this.status = l1l;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        return this.status.IL1Iii();
    }

    public void addRelatedAddress(llliI lllii) {
        Iterator<llliI> it = this.relatedAddresses.iterator();
        while (it.hasNext()) {
            if (it.next().IL1Iii(lllii)) {
                return;
            }
        }
        this.relatedAddresses.add(lllii);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder();
        if (this.time != -1) {
            sb.append("(time ");
            sb.append(this.time);
            sb.append(") ");
        }
        sb.append(this.status.getMessage());
        if (!this.relatedAddresses.isEmpty()) {
            sb.append("\nRelated addresses:\n");
            boolean z = true;
            for (llliI lllii : this.relatedAddresses) {
                if (!z) {
                    sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                }
                sb.append(lllii.toString());
                z = false;
            }
        }
        return sb.toString();
    }

    public L1l getStatus() {
        return this.status;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public IndexException(String str) {
        this(new li11(4, "org.greenrobot.eclipse.jdt.core", str));
    }
}
