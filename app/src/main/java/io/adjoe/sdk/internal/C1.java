package io.adjoe.sdk.internal;

import android.content.Context;
import io.adjoe.sdk.internal.I11L;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.time.format.DateTimeFormatter;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import p034Il.AbstractC1217LLlI1;
import p034Il.C1214ili;
import p034Il.iIlL1;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class C1 {
    public static void IL1Iii(Context context, String str, int i) {
        ZipInputStream zipInputStream;
        Context applicationContext = context.getApplicationContext();
        try {
            String canonicalPath = new File(I11L.lLi1LL.IL1Iii(applicationContext)).getCanonicalPath();
            File file = new File(canonicalPath, "ow.zip");
            try {
                byte[] bArrILil = AbstractC1217LLlI1.ILil(file);
                if (!AbstractC1217LLlI1.IL1Iii(bArrILil).equals(str)) {
                    iIlL1.m1229iILLL1("AdjoeBackend", "Checksums do not match: expected " + str + ", but got " + AbstractC1217LLlI1.IL1Iii(bArrILil));
                    throw new C1214ili(803, "checksums do not match");
                }
                byte[] bArr = new byte[1024];
                ZipInputStream zipInputStream2 = null;
                try {
                    try {
                        iIlL1.I1I("AdjoeBackend", "Attempting to unzip the bundle now to " + canonicalPath);
                        zipInputStream = new ZipInputStream(new FileInputStream(file));
                        while (true) {
                            try {
                                ZipEntry nextEntry = zipInputStream.getNextEntry();
                                if (nextEntry == null) {
                                    llI.f30634ILil.IL1Iii(applicationContext).m10916lLi1LL("n", Integer.valueOf(i));
                                    iIlL1.I1I("AdjoeBackend", "unzipBundle: cleanup/file deletion done?: " + file.delete());
                                    iIlL1.I1I("AdjoeBackend", "Successfully unzipped the bundle");
                                    I11L.m108371(zipInputStream);
                                    return;
                                }
                                iIlL1.I1I("AdjoeBackend", "Unzipping entry " + nextEntry);
                                ILil(canonicalPath, bArr, zipInputStream, nextEntry);
                            } catch (IOException e) {
                                e = e;
                                zipInputStream2 = zipInputStream;
                                throw new C1214ili(809, e);
                            } catch (Throwable th) {
                                th = th;
                                I11L.m108371(zipInputStream);
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        zipInputStream = zipInputStream2;
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (NoSuchAlgorithmException e3) {
                iIlL1.m1229iILLL1("AdjoeBackend", "Could not calculate checksum");
                throw new C1214ili(808, e3);
            }
        } catch (IOException e4) {
            iIlL1.m1226IiL("AdjoeBackend", "Could not get canonical path of Util.JSBundle.getDirectory(context)", e4);
        }
    }

    public static void ILil(String str, byte[] bArr, ZipInputStream zipInputStream, ZipEntry zipEntry) throws Throwable {
        String canonicalPath;
        File file = new File(str, zipEntry.getName());
        FileOutputStream fileOutputStream = null;
        try {
            try {
                canonicalPath = file.getCanonicalPath();
            } catch (SecurityException e) {
                e = e;
            }
            if (!canonicalPath.startsWith(str)) {
                iIlL1.I1I("AdjoeBackend", "Zip entry " + zipEntry + " would not be extracted inside the bundle directory, thus skipping it (bundleDirectory = " + str + ", canonicalPath = " + canonicalPath + ").");
                zipInputStream.closeEntry();
                DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
                return;
            }
            if (zipEntry.isDirectory()) {
                iIlL1.I1I("AdjoeBackend", "Creating directory " + file);
                iIlL1.I1I("AdjoeBackend", "unzipBundle: is directory created: " + file.mkdir());
                zipInputStream.closeEntry();
                DateTimeFormatter dateTimeFormatter2 = I11L.f30561IL1Iii;
                return;
            }
            iIlL1.I1I("AdjoeBackend", "Recreating file " + file);
            boolean zDelete = file.delete();
            boolean zCreateNewFile = file.createNewFile();
            iIlL1.I1I("AdjoeBackend", "unzipBundle: file deleted: " + zDelete);
            iIlL1.I1I("AdjoeBackend", "unzipBundle: file created: " + zCreateNewFile);
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            while (true) {
                try {
                    int i = zipInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        fileOutputStream2.write(bArr, 0, i);
                    }
                } catch (SecurityException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    iIlL1.m1231il("AdjoeBackend", "Could not get canonical path for " + file + " (bundleDirectory = " + str + ", zipEntry.getName() = " + zipEntry.getName() + ")", e);
                    fileOutputStream2 = fileOutputStream;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    zipInputStream.closeEntry();
                    I11L.m108371(fileOutputStream);
                    throw th;
                }
                zipInputStream.closeEntry();
                I11L.m108371(fileOutputStream2);
            }
            iIlL1.I1I("AdjoeBackend", "Unzipped entry " + zipEntry);
            zipInputStream.closeEntry();
            I11L.m108371(fileOutputStream2);
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
