package com.smartdigimkt.l0;

import com.smartdigimkt.h0.j;
import com.smartdigimkt.h0.l;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class f extends j<String> {
    private static final String o = "f";
    private Map<String, String> l;
    private com.smartdigimkt.k0.b[] m;
    private String n;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.smartdigimkt.h0.j
    public void a(OutputStream outputStream) {
        DataOutputStream dataOutputStream = (DataOutputStream) outputStream;
        try {
            try {
                try {
                    com.smartdigimkt.k0.b[] bVarArr = this.m;
                    if (bVarArr != null) {
                        for (com.smartdigimkt.k0.b bVar : bVarArr) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("--");
                            sb.append(this.n);
                            sb.append(IOUtils.LINE_SEPARATOR_WINDOWS);
                            sb.append("Content-Disposition: form-data;name=\"" + bVar.h() + "\";filename=\"" + bVar.e() + "\"\r\n");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Content-Type: ");
                            sb2.append(bVar.b());
                            sb2.append("\r\n\r\n");
                            sb.append(sb2.toString());
                            dataOutputStream.write(sb.toString().getBytes());
                            if (bVar.g() != null) {
                                byte[] bArr = new byte[1024];
                                int i = 0;
                                while (true) {
                                    int i2 = bVar.g().read(bArr);
                                    if (i2 == -1) {
                                        break;
                                    }
                                    dataOutputStream.write(bArr, 0, i2);
                                    i += i2;
                                    com.smartdigimkt.h0.e<T> eVar = this.e;
                                    if (eVar != 0) {
                                        eVar.a(bVar.f(), i);
                                    }
                                }
                                bVar.g().close();
                            } else {
                                dataOutputStream.write(bVar.c(), 0, bVar.c().length);
                            }
                            dataOutputStream.write(IOUtils.LINE_SEPARATOR_WINDOWS.getBytes());
                        }
                    }
                    dataOutputStream.writeBytes("--" + this.n + "--\r\n");
                    dataOutputStream.flush();
                    dataOutputStream.close();
                } catch (IOException e) {
                    e.getMessage();
                    this.e.a(new com.smartdigimkt.i0.a(2, null));
                    dataOutputStream.close();
                }
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.h0.j
    public byte[] g() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : this.l.entrySet()) {
            sb.append("--");
            sb.append(this.n);
            sb.append(IOUtils.LINE_SEPARATOR_WINDOWS);
            sb.append("Content-Disposition: form-data; name=\"" + entry.getKey() + "\"\r\n\r\n");
            sb.append(entry.getValue());
            sb.append(IOUtils.LINE_SEPARATOR_WINDOWS);
        }
        return sb.toString().getBytes();
    }

    public f(int i, String str, Map<String, String> map, com.smartdigimkt.k0.b[] bVarArr, com.smartdigimkt.h0.e<String> eVar) {
        super(i, str, eVar);
        this.n = "---------Ij5ei4KM7KM7ae0KM7cH2ae0Ij5Ef1";
        this.l = map;
        this.m = bVarArr;
    }

    @Override // com.smartdigimkt.h0.j
    public void q() {
        super.q();
        HashMap map = new HashMap();
        map.put("Content-Type", "multipart/form-data; boundary=" + this.n);
        a((Map<String, String>) map);
    }

    @Override // com.smartdigimkt.h0.j
    public l<String> a(com.smartdigimkt.n0.c cVar) {
        try {
            return l.a(new String(cVar.b, com.smartdigimkt.o0.d.a(cVar.d)), cVar);
        } catch (UnsupportedEncodingException e) {
            e.getMessage();
            return l.a(new com.smartdigimkt.i0.a(8, cVar));
        }
    }
}
