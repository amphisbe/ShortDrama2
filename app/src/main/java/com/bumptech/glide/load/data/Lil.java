package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Lil extends lIiI {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final UriMatcher f4537LlIl;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final InputStream m4245il(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f4537LlIl = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    @Override // com.bumptech.glide.load.data.IL
    public Class IL1Iii() {
        return InputStream.class;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final InputStream m4243L11I(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        int iMatch = f4537LlIl.match(uri);
        if (iMatch != 1) {
            if (iMatch == 3) {
                return m4245il(contentResolver, uri);
            }
            if (iMatch != 5) {
                return contentResolver.openInputStream(uri);
            }
        }
        Uri uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (uriLookupContact != null) {
            return m4245il(contentResolver, uriLookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    public Lil(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // com.bumptech.glide.load.data.lIiI
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InputStream mo4233lLi1LL(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        InputStream inputStreamM4243L11I = m4243L11I(uri, contentResolver);
        if (inputStreamM4243L11I != null) {
            return inputStreamM4243L11I;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }

    @Override // com.bumptech.glide.load.data.lIiI
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void Ilil(InputStream inputStream) throws IOException {
        inputStream.close();
    }
}
